package io.github.ptsat.digitalb2bclient.config;

import java.util.Map;
import java.util.concurrent.TimeUnit;

public class Config {

    private int connectionTimeout;
    private int readTimeout;
    private int writeTimeout;
    private int maxConnectionPool;
    private int keepAliveDuration;
    private TimeUnit httpClientTimeUnit;
    private Map<String, String> customHeaders;

    private String baseURL;
    private String tokenURL;

    private String clientID;

    private final String clientSecret;

    private final String privateKey;
    private final String publicKey;

    private final boolean isProduction;

    private final static String productionBasedURL = "https://b2b.tokopedia.com/api/v2";
    private final static String playgroundBasedURL = "https://b2b-playground.tokopedia.com/api/v2";
    private final static  String defaultTokenURL = "https://accounts.tokopedia.com/token";

    public Config(
            int connectionTimeout,
            int readTimeout,
            int writeTimeout,
            int maxConnectionPool,
            int keepAliveDuration,
            String tokenURL,
            String baseURL,
            String clientID,
            String clientSecret,
            String privateKey,
            String publicKey,
            boolean isProduction
            ) {
        this.connectionTimeout = connectionTimeout;
        this.readTimeout = readTimeout;
        this.writeTimeout = writeTimeout;
        this.maxConnectionPool = maxConnectionPool;
        this.keepAliveDuration = keepAliveDuration;
        this.isProduction = isProduction;
        this.baseURL = baseURL;
        this.tokenURL = tokenURL;
        this.clientSecret = clientSecret;
        this.clientID=clientID;
        this.privateKey = privateKey;
        this.publicKey= publicKey;
    }

    public void setHttpClientTimeUnit(TimeUnit httpClientTimeUnit) {
        this.httpClientTimeUnit = httpClientTimeUnit;
    }

    /**
     * set connect timeout with time unit HttpClient
     *
     * @param connectionTimeout
     * @param timeUnit
     */
    public void setConnectionTimeout(final int connectionTimeout, TimeUnit timeUnit) {
        this.connectionTimeout = connectionTimeout;
        this.httpClientTimeUnit = timeUnit;
    }

    /**
     * set connect timeout HttpClient
     *
     * @param connectionTimeout int connection time out unit durations is seconds
     */
    public void setConnectionTimeout(final int connectionTimeout) {
        this.setConnectionTimeout(connectionTimeout, null);
    }

    /**
     * set read timeout with time unit HttpClient
     *
     * @param readTimeout
     * @param timeUnit
     */
    public void setReadTimeout(final int readTimeout, TimeUnit timeUnit) {
        this.readTimeout = readTimeout;
        this.httpClientTimeUnit = timeUnit;
    }

    /**
     * Set read timeout HttpClient
     *
     * @param readTimeout int read time out unit durations is seconds
     */
    public void setReadTimeout(final int readTimeout) {
        this.setReadTimeout(readTimeout, null);
    }

    /**
     * set write timeout with time unit HttpClient
     *
     * @param writeTimeout
     * @param timeUnit
     */
    public void setWriteTimeout(final int writeTimeout, TimeUnit timeUnit) {
        this.writeTimeout = writeTimeout;
        this.httpClientTimeUnit = timeUnit;
    }

    /**
     * Set write timeout HttpClient
     *
     * @param writeTimeout int write time out unit durations is seconds
     */
    public void setWriteTimeout(final int writeTimeout) {
        this.setWriteTimeout(writeTimeout, null);
    }

    /**
     * Set max connection pool
     *
     * @param maxConnectionPool int max connection pool
     */
    public void setMaxConnectionPool(int maxConnectionPool) {
        this.maxConnectionPool = maxConnectionPool;
    }

    /**
     * set keep alive duration with time unit HttpClient
     *
     * @param keepAliveDuration
     * @param timeUnit
     */
    public void setKeepAliveDuration(final int keepAliveDuration, TimeUnit timeUnit) {
        this.keepAliveDuration = keepAliveDuration;
        this.httpClientTimeUnit = timeUnit;
    }

    /**
     * Set keep alive durations
     *
     * @param keepAliveDuration int keep alive duration, unit is seconds
     */
    public void setKeepAliveDuration(int keepAliveDuration) {
        this.setKeepAliveDuration(keepAliveDuration, null);
    }

    /**
     * Get http client connection timeout
     *
     * @return connection timeout
     */
    public int getConnectionTimeout() {
        if (connectionTimeout < 1) {
            return ConfigBuilder.DEFAULT_CONNECT_TIMEOUT;
        }
        return connectionTimeout;
    }

    /**
     * Get http client read timeout
     *
     * @return read timeout
     */
    public int getReadTimeout() {
        if (readTimeout < -1) {
            return ConfigBuilder.DEFAULT_READ_TIMEOUT;
        }
        return readTimeout;
    }

    /**
     * Get http client write timeout
     *
     * @return write timeout
     */
    public int getWriteTimeout() {
        if (writeTimeout < -1) {
            return ConfigBuilder.DEFAULT_WRITE_TIMEOUT;
        }
        return writeTimeout;
    }

    /**
     * Get http client max connection pool
     *
     * @return max connection pool
     */
    public int getMaxConnectionPool() {
        if (maxConnectionPool < -1) {
            return ConfigBuilder.DEFAULT_MAX_CONNECTION_POOL_SIZE;
        }
        return maxConnectionPool;
    }

    /**
     * Get http client keep alive durations
     *
     * @return keep alive durations
     */
    public int getKeepAliveDuration() {
        if (keepAliveDuration < -1) {
            return ConfigBuilder.DEFAULT_KEEP_ALIVE_DURATION;
        }
        return keepAliveDuration;
    }

    public TimeUnit getHttpClientTimeUnit() {
        return (httpClientTimeUnit != null) ? httpClientTimeUnit : TimeUnit.SECONDS;
    }

    public Map<String, String> getCustomHeaders() {
        return customHeaders;
    }

    public void setCustomHeaders(Map<String, String> customHeaders) {
        this.customHeaders = customHeaders;
    }

    public String getBaseURL(){
        if (this.baseURL != null && !this.baseURL.isEmpty()){
            return this.baseURL;
        }
        if (this.isProduction()){
            return productionBasedURL;
        }
        return playgroundBasedURL;
    }

    public String getTokenURL(){
        if (this.tokenURL != null && !this.tokenURL.isEmpty()){
            return this.baseURL;
        }
        return defaultTokenURL;
    }

    public boolean isProduction(){
        return this.isProduction;
    }

    public String getPublicKey(){
        return this.publicKey;
    }

    public String getPrivateKey(){
        return this.privateKey;
    }

    public String getClientSecret(){
        return this.clientSecret;
    }

    public String getClientID() {
        return clientID;
    }

    public static ConfigBuilder builder() {
        return new ConfigBuilder();
    }
}
