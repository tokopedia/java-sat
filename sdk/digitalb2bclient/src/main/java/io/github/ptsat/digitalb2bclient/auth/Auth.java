package io.github.ptsat.digitalb2bclient.auth;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.ptsat.digitalb2bclient.config.Config;
import io.github.ptsat.digitalb2bclient.utils.Headers;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Base64;

public class Auth {
    private Config config;
    private HttpClient client;

    private TokenResponse tokenResponse;
    public Auth(Config config, HttpClient client) {
        this.config = config;
        this.client = client;
    }

    private String generateBasicAuth() {
        return Base64.
                getEncoder().
                encodeToString((this.config.getClientID() + ":" + this.config.getClientSecret()).getBytes());
    }

    private TokenResponse getToken() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(this.config.getTokenURL() + "?grant_type=client_credentials"))
                .header(Headers.AUTHORIZATION, "Basic " + this.generateBasicAuth())
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200){
            throw new Exception("failed to get token with http code:"+response.statusCode()+" resp:"+response.body());
        }
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(response.body(),TokenResponse.class);
    }

    public String getAccessToken()throws Exception{
        if (this.tokenResponse == null){
            this.tokenResponse = getToken();
            return this.tokenResponse.getAccess_token();
        }

        // if the token expires, re-fetch.
        if (this.tokenResponse.isExpired()){
            this.tokenResponse = getToken();
        }

        return this.tokenResponse.getAccess_token();
    }
}
