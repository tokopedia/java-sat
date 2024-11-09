package com.tokopedia.digitalb2bclient.productlist;


import com.tokopedia.digitalb2bclient.entity.*;
import okhttp3.*;
import okhttp3.Request;

public class ProductListFetcherImpl implements ProductListFetcher {
    String url;
    OkHttpClient client;

    public ProductListFetcherImpl(String baseURL, OkHttpClient client) {
        this.url = baseURL+"/product-list";
        this.client = client;
    }

    @Override
    public ProductListResponse Fetch(ProductListPayload payload) throws Exception {
        Request request = new Request.Builder()
                .url(this.url)
                .headers(Headers.of(payload.getHeaders()))
                .get()
                .build();

        Response response = client.newCall(request).execute();
        ProductListResponse resp = new ProductListResponse(
                response.body().string());
        return resp;
    }
}
