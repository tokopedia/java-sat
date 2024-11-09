package com.tokopedia.digitalb2bclient.inquiry;

import com.tokopedia.digitalb2bclient.entity.InquiryPayload;
import com.tokopedia.digitalb2bclient.entity.InquiryResponse;
import com.tokopedia.digitalb2bclient.httpclient.APIHttpClient;

import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class InquiryFetcherImpl implements InquiryFetcher {
    String url;
    OkHttpClient client;

    public InquiryFetcherImpl(String baseURL, OkHttpClient client) {
        this.url = baseURL+"/inquiry";
        this.client = client;
    }

    @Override
    public InquiryResponse Fetch(InquiryPayload payload) throws Exception {
        RequestBody body = RequestBody.create(payload.getPayload(), APIHttpClient.JSON);
        Request request = new Request.Builder()
                .url(this.url)
                .headers(Headers.of(payload.getHeaders()))
                .post(body)
                .build();

        Response response = client.newCall(request).execute();
        return new InquiryResponse(response.body().string());
    }
}
