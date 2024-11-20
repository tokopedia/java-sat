package io.github.ptsat.digitalb2bclient.balance;

import io.github.ptsat.digitalb2bclient.auth.Auth;
import io.github.ptsat.digitalb2bclient.entity.CheckBalanceResponse;
import io.github.ptsat.digitalb2bclient.utils.RequestBuilder;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class CheckBalanceFetcherImpl implements CheckBalanceFetcher {
    String url;
    HttpClient client;

    Auth auth;

    public CheckBalanceFetcherImpl(String baseURL, HttpClient client, Auth auth) {
        this.url = baseURL+"/account";
        this.client = client;
        this.auth = auth;
    }

    @Override
    public CheckBalanceResponse Fetch() throws Exception {
        HttpRequest request = RequestBuilder.getCommonRequest(this.auth.getAccessToken())
                .uri(URI.create(this.url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200){
            throw new Exception("failed to get token with http code "+response.statusCode());
        }
        return new CheckBalanceResponse( response.body());
    }
}
