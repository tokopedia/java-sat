package com.tokopedia.digitalb2bclient.httpclient;

import com.tokopedia.digitalb2bclient.config.Config;
import okhttp3.ConnectionPool;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;

/**
 * HttpClient class
 */
public class APIHttpClient {
    public static final MediaType JSON = MediaType.parse("application/json; charset=utf-8");
    public Config config;

    /**
     * APIHttpClient constructor
     *
     * @param config Tokopedia {@link Config configuration}
     */
    public APIHttpClient(Config config) {
        this.config = config;
    }

    /**
     * HttpClient configuration
     *
     * @return OkHttpClient {@link OkHttpClient}
     */
    public static OkHttpClient buildHttpClient(Config config) {
        OkHttpClient httpClient = new OkHttpClient();

        // setup connection pool
        ConnectionPool connectionPool = new ConnectionPool(
                config.getMaxConnectionPool(),
                config.getKeepAliveDuration(),
                config.getHttpClientTimeUnit());

        return httpClient.newBuilder()
                .connectTimeout(config.getConnectionTimeout(), config.getHttpClientTimeUnit())
                .readTimeout(config.getReadTimeout(), config.getHttpClientTimeUnit())
                .writeTimeout(config.getWriteTimeout(), config.getHttpClientTimeUnit())
                .connectionPool(connectionPool)
                .build();
    }
}
