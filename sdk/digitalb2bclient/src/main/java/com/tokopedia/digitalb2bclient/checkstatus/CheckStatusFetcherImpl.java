package com.tokopedia.digitalb2bclient.checkstatus;

import com.tokopedia.digitalb2bclient.auth.Auth;
import com.tokopedia.digitalb2bclient.entity.CheckStatusPayload;
import com.tokopedia.digitalb2bclient.entity.CheckStatusResponse;
import com.tokopedia.digitalb2bclient.entity.Header;

import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class CheckStatusFetcherImpl implements CheckStatusFetcher {
    private final String url;
    private final OkHttpClient client;

    public CheckStatusFetcherImpl(String baseURL, OkHttpClient client) {
        this.client = client;
        this.url = baseURL+"/order";
    }

    @Override
    public CheckStatusResponse Fetch(CheckStatusPayload payload) throws Exception {
        Request request = new Request.Builder()
                .url(this.url + "/" + payload.getRequestId())
                .headers(Headers.of(payload.getHeaders()))
                .get()
                .build();

        Response response = client.newCall(request).execute();
        CheckStatusResponse resp = new CheckStatusResponse(
                response.header(Header.SIGNATURE),
                response.body().string());
        return resp;
    }
}
