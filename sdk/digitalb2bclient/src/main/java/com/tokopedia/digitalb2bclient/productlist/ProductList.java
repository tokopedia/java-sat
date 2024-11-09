package com.tokopedia.digitalb2bclient.productlist;

import com.tokopedia.digitalb2bclient.entity.*;

import java.util.Map;

public class ProductList {
    private String version;
    private ProductListFetcher fetcher;

    public ProductList(
            String version,
            ProductListFetcher fetcher) throws Exception {
        this.version = version;
        this.fetcher = fetcher;
    }

    public ProductListPayload getPayload(ProductListRequest req) {
        return new ProductListPayload(
                generateHeaders(req));
    }

    private Map<String, String> generateHeaders(ProductListRequest req) {
        return Header.generateCommonHeaders(
                req.getToken(),
                version);
    }

    public ProductListResponse execute(ProductListPayload payload) throws Exception {
        return this.fetcher.Fetch(payload);
    }
}
