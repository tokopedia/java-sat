package io.github.ptsat.digitalb2bclient.productlist;


import io.github.ptsat.digitalb2bclient.auth.Auth;
import io.github.ptsat.digitalb2bclient.entity.ProductListResponse;
import io.github.ptsat.digitalb2bclient.utils.RequestBuilder;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ProductListFetcherImpl implements ProductListFetcher {
    String url;
    HttpClient client;
    Auth auth;

    public ProductListFetcherImpl(String baseURL, HttpClient client, Auth auth) {
        this.url = baseURL+"/product-list";
        this.client = client;
        this.auth = auth;
    }

    public ProductListResponse Fetch() throws Exception {
        HttpRequest request = RequestBuilder.getCommonRequest(this.auth.getAccessToken())
                .uri(URI.create(this.url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        ProductListResponse resp = new ProductListResponse(
                response.body());
        return resp;
    }
}
