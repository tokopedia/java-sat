package com.tokopedia.auth;

import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

import org.apache.http.HttpHeaders;

import com.fasterxml.jackson.databind.ObjectMapper;

import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import sun.security.krb5.Config;

public class Auth {
    private Config config;
    OkHttpClient client;

    public Auth(Config config, OkHttpClient client) {
        this.config = config;
        this.client = client;
    }

    public String generateBasicAuth() {
        return Base64.getEncoder().encodeToString((this.config.get + ":" + this.clientSecret).getBytes());
    }

    public TokenResponse getToken() throws Exception {
        Map<String, String> headers = new HashMap<String, String>();
        headers.put(HttpHeaders.AUTHORIZATION, "Basic " + this.generateBasicAuth());
        RequestBody body = RequestBody.create(
                "grant_type=client_credentials",
                null);

        Request request = new Request.Builder()
                .url(this.tokenURL)
                .headers(Headers.of(headers))
                .post(body)
                .build();

        Response response = client.newCall(request).execute();
        ObjectMapper objectMapper = new ObjectMapper();
        TokenResponse tokenResponse = objectMapper.readValue(
                response.body().string(),
                TokenResponse.class);
        return tokenResponse;

    }
}
