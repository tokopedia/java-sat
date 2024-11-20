package io.github.ptsat.digitalb2bclient.checkout;

import io.github.ptsat.digitalb2bclient.auth.Auth;
import io.github.ptsat.digitalb2bclient.entity.CheckOutPayload;
import io.github.ptsat.digitalb2bclient.entity.CheckOutResponse;
import io.github.ptsat.digitalb2bclient.entity.Header;
import io.github.ptsat.digitalb2bclient.utils.RequestBuilder;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class CheckOutFetcherImpl implements CheckOutFetcher {
    String url;
    HttpClient client;

    Auth auth;

    public CheckOutFetcherImpl(String baseURL, HttpClient client, Auth auth) {
        this.url = baseURL+"/order";
        this.client = client;
        this.auth = auth;
    }

    @Override
    public CheckOutResponse Fetch(CheckOutPayload payload) throws Exception {

        HttpRequest request = RequestBuilder.getCommonRequest(this.auth.getAccessToken())
                .uri(URI.create(this.url))
                .header(Header.SIGNATURE,payload.getSignature())
                .POST(HttpRequest.BodyPublishers.ofString(payload.getPayload()))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        return new CheckOutResponse(response.body());
    }
}
