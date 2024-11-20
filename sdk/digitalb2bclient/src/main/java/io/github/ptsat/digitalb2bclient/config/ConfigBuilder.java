package io.github.ptsat.digitalb2bclient.config;

import java.util.concurrent.TimeUnit;

public class ConfigBuilder {
    private int connectionTimeout;
    private int readTimeout;
    private int writeTimeout;

    private int maxConnectionPoolSize;
    private int keepAliveDuration;
    private TimeUnit httpClientTimeUnit;

    private boolean isProduction;
    private String clientSecret;
    private String clientID;
    private String privateKey;
    private String satPublicKey;
    private String tokenURL;
    private String baseURL;

    /**
     * Default constructor ConfigBuilder
     */
    public ConfigBuilder() {
        this.connectionTimeout = Tokopedia.getConnectTimeout();
        this.readTimeout = Tokopedia.getReadTimeout();
        this.maxConnectionPoolSize = Tokopedia.getMaxConnectionPool();
        this.keepAliveDuration = Tokopedia.getKeepAliveDuration();
        this.writeTimeout = Tokopedia.getWriteTimeout();
    }

    public static final int DEFAULT_CONNECT_TIMEOUT = 30; // SECOND
    public static final int DEFAULT_READ_TIMEOUT = 10; // SECOND
    public static final int DEFAULT_WRITE_TIMEOUT = 10; // SECOND
    public static final int DEFAULT_MAX_CONNECTION_POOL_SIZE = 16;
    public static final int DEFAULT_KEEP_ALIVE_DURATION = 300; // SECOND


    /**
     * Set http client connect timeout with time unit
     *
     * @param connectionTimeout
     * @param timeUnit
     * @return
     */
    public ConfigBuilder setConnectionTimeout(final int connectionTimeout, TimeUnit timeUnit) {
        this.connectionTimeout = connectionTimeout;
        this.httpClientTimeUnit = timeUnit;
        return this;
    }

    /**
     * Set http client connect timeout
     *
     * @param connectionTimeout Http client connect timeout
     * @return {@link ConfigBuilder
     *         ConfigBuilder}
     */
    public ConfigBuilder setConnectionTimeout(final int connectionTimeout) {
        return setConnectionTimeout(connectionTimeout, null);
    }

    /**
     * Set http client read timeout with time unit
     *
     * @param readTimeout
     * @param timeUnit
     * @return
     */
    public ConfigBuilder setReadTimeout(final int readTimeout, TimeUnit timeUnit) {
        this.readTimeout = readTimeout;
        this.httpClientTimeUnit = timeUnit;
        return this;
    }

    /**
     * Set http client read timeout
     *
     * @param readTimeout Http client read timeout
     * @return {@link ConfigBuilder
     *         ConfigBuilder}
     */
    public ConfigBuilder setReadTimeout(final int readTimeout) {
        return setReadTimeout(readTimeout, null);
    }

    /**
     * Set http client write timeout with time unit
     *
     * @param writeTimeout
     * @param timeUnit
     * @return
     */
    public ConfigBuilder setWriteTimeout(final int writeTimeout, TimeUnit timeUnit) {
        this.writeTimeout = writeTimeout;
        this.httpClientTimeUnit = timeUnit;
        return this;
    }

    /**
     * Set http client write timeout
     *
     * @param writeTimeout Http client write timeout
     * @return {@link ConfigBuilder
     *         ConfigBuilder}
     */
    public ConfigBuilder setWriteTimeout(final int writeTimeout) {
        return setWriteTimeout(writeTimeout, null);
    }

    /**
     * Set Tokopedia max connection pool size
     * 
     * @param connectionPoolSize Max http client connection pool size
     * @return {@link ConfigBuilder
     *         ConfigBuilder}
     */
    public ConfigBuilder setMaxConnectionPoolSize(final int connectionPoolSize) {
        this.maxConnectionPoolSize = connectionPoolSize;
        return this;
    }

    /**
     * Set Tokopedia keep alive durations with time unit
     *
     * @param keepAliveDuration
     * @param timeUnit
     * @return
     */
    public ConfigBuilder setKeepAliveDuration(final int keepAliveDuration, TimeUnit timeUnit) {
        this.keepAliveDuration = keepAliveDuration;
        this.httpClientTimeUnit = timeUnit;
        return this;
    }

    /**
     * Set Tokopedia keep alive durations
     *
     * @param keepAliveDuration http client keep alive durations
     * @return {@link ConfigBuilder
     *         ConfigBuilder}
     */
    public ConfigBuilder setKeepAliveDuration(final int keepAliveDuration) {
        return setKeepAliveDuration(keepAliveDuration, null);
    }

    public ConfigBuilder setClientID(final String clientID){
        this.clientID = clientID;
        return this;
    }

    public ConfigBuilder setIsProduction(final Boolean isProduction){
        this.isProduction = isProduction;
        return this;
    }

    public ConfigBuilder setClientSecret(final String clientSecret){
        this.clientSecret = clientSecret;
        return this;
    }

    public ConfigBuilder setPrivateKey(final String privateKey){
        this.privateKey = privateKey;
        return this;
    }

    public ConfigBuilder setSATPublicKey(final String satPublicKey){
        this.satPublicKey = satPublicKey;
        return this;
    }

    public ConfigBuilder setBaseURL(final String baseURL){
        this.baseURL = baseURL;
        return this;
    }

    public ConfigBuilder setTokenURL(final String tokenURL){
        this.tokenURL = tokenURL;
        return this;
    }

    /**
     * Build Config object from builder
     *
     * @return {@link Config Config}
     */
    public Config build() {
        return new Config(
                this.connectionTimeout,
                this.readTimeout,
                this.writeTimeout,
                this.maxConnectionPoolSize,
                this.keepAliveDuration,
                this.tokenURL,
                this.baseURL,
                this.clientID,
                this.clientSecret,
                this.privateKey,
                this.satPublicKey,
                this.isProduction
                );
    }

}
