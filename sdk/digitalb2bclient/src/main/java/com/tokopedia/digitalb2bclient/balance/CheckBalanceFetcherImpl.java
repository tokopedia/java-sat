package com.tokopedia.digitalb2bclient.balance;

import com.tokopedia.digitalb2bclient.entity.*;
import okhttp3.*;
import okhttp3.Request;

public class CheckBalanceFetcherImpl implements CheckBalanceFetcher {
    String url;
    OkHttpClient client;

    public CheckBalanceFetcherImpl(String baseURL, OkHttpClient client) {
        this.url = baseURL+"/account";
        this.client = client;
    }

    @Override
    public CheckBalanceResponse Fetch(CheckBalancePayload payload) throws Exception {
        Request request = new Request.Builder()
                .url(this.url)
                .headers(Headers.of(payload.getHeaders()))
                .get()
                .build();

        Response response = client.newCall(request).execute();
        return new CheckBalanceResponse(
                response.body().string());
    }
}
