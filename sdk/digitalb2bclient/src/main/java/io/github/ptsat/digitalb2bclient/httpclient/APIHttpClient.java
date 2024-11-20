package io.github.ptsat.digitalb2bclient.httpclient;

import io.github.ptsat.digitalb2bclient.config.Config;

import java.net.http.HttpClient;
import java.time.Duration;

/**
 * HttpClient class
 */
public class APIHttpClient {
    private Config config;

    private HttpClient client;

    /**
     * APIHttpClient constructor
     *
     * @param config Tokopedia {@link Config configuration}
     */
    public APIHttpClient(Config config) {
        this.config = config;
        this.client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(config.getConnectionTimeout()))
                .build();
    }

    public static HttpClient buildHttpClient(Config config){
        return HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(config.getConnectionTimeout()))
                .build();
    }
}
