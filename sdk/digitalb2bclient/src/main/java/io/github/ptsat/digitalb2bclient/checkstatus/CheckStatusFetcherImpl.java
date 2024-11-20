package io.github.ptsat.digitalb2bclient.checkstatus;

import io.github.ptsat.digitalb2bclient.auth.Auth;
import io.github.ptsat.digitalb2bclient.entity.CheckStatusPayload;
import io.github.ptsat.digitalb2bclient.entity.CheckStatusResponse;
import io.github.ptsat.digitalb2bclient.entity.Header;
import io.github.ptsat.digitalb2bclient.utils.RequestBuilder;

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
