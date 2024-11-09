package com.tokopedia.digitalb2bclient.checkout;

import com.tokopedia.digitalb2bclient.entity.CheckOutPayload;
import com.tokopedia.digitalb2bclient.entity.CheckOutResponse;
import com.tokopedia.digitalb2bclient.httpclient.APIHttpClient;

import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class CheckOutFetcherImpl implements CheckOutFetcher {
    String url;
    OkHttpClient client;

    public CheckOutFetcherImpl(String baseURL, OkHttpClient client) {
        this.url = baseURL+"/order";
        this.client = client;
    }

    @Override
    public CheckOutResponse Fetch(CheckOutPayload payload) throws Exception {
        RequestBody body = RequestBody.create(payload.getPayload(), APIHttpClient.JSON);
        Request request = new Request.Builder()
                .url(this.url)
                .headers(Headers.of(payload.getHeaders()))
                .post(body)
                .build();

        Response response = client.newCall(request).execute();
        return new CheckOutResponse(response.body().string());
    }
}
