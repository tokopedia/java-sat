package com.sat.digitalb2bclient.checkstatus;

import com.sat.digitalb2bclient.auth.Auth;
import com.sat.digitalb2bclient.entity.CheckStatusPayload;
import com.sat.digitalb2bclient.entity.CheckStatusResponse;
import com.sat.digitalb2bclient.entity.Header;
import com.sat.digitalb2bclient.utils.RequestBuilder;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class CheckStatusFetcherImpl implements CheckStatusFetcher {
    private final String url;
    private final HttpClient client;

    private final Auth auth;

    public CheckStatusFetcherImpl(String baseURL, HttpClient client, Auth auth) {
        this.client = client;
        this.url = baseURL+"/order";
        this.auth = auth;
    }

    @Override
    public CheckStatusResponse Fetch(CheckStatusPayload payload) throws Exception {
        HttpRequest request = RequestBuilder.getCommonRequest(this.auth.getAccessToken())
                .uri(URI.create(this.url + "/" + payload.getRequestId()))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        return new CheckStatusResponse(
                response.headers().allValues(Header.SIGNATURE).get(0),
                response.body());
    }
}
