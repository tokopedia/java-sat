package com.tokopedia.digitalb2bclient.auth;

import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.*;
import org.apache.http.HttpHeaders;
import com.tokopedia.digitalb2bclient.config.Config;

import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

public class Auth {
    private Config config;
    OkHttpClient client;

    public Auth(Config config, OkHttpClient client) {
        this.config = config;
        this.client = client;
    }

    public String generateBasicAuth() {
        return Base64.
                getEncoder().
                encodeToString((this.config.getClientID() + ":" + this.config.getClientSecret()).getBytes());
    }

    public TokenResponse getToken() throws Exception {
        Map<String, String> headers = new HashMap<String, String>();
        headers.put(HttpHeaders.AUTHORIZATION, "Basic " + this.generateBasicAuth());
        RequestBody body = RequestBody.create(
                "grant_type=client_credentials",
                null);

        Request request = new Request.Builder()
                .url(this.config.getTokenURL())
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

    public String getAccessToken()throws Exception{
            return getToken().getAccessToken();
    }
}
