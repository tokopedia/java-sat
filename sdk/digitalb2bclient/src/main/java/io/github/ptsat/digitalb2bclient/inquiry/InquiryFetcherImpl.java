package io.github.ptsat.digitalb2bclient.inquiry;

import io.github.ptsat.digitalb2bclient.auth.Auth;
import io.github.ptsat.digitalb2bclient.entity.InquiryPayload;
import io.github.ptsat.digitalb2bclient.entity.InquiryResponse;

import io.github.ptsat.digitalb2bclient.utils.RequestBuilder;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class InquiryFetcherImpl implements InquiryFetcher {
    String url;
    HttpClient client;
    Auth auth;

    public InquiryFetcherImpl(String baseURL, HttpClient client, Auth auth) {
        this.url = baseURL+"/inquiry";
        this.client = client;
        this.auth = auth;
    }

    @Override
    public InquiryResponse Fetch(InquiryPayload payload) throws Exception {

        HttpRequest request =  RequestBuilder.getCommonRequest(this.auth.getAccessToken())
                .uri(URI.create(this.url))
                .POST(HttpRequest.BodyPublishers.ofString(payload.getPayload()))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return new InquiryResponse(response.body());
    }
}
