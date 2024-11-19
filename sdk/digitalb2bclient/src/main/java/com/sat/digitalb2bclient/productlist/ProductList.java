package com.sat.digitalb2bclient.productlist;

import com.sat.digitalb2bclient.entity.ProductListResponse;

public class ProductList {
    private ProductListFetcher fetcher;

    public ProductList(
            ProductListFetcher fetcher) throws Exception {
        this.fetcher = fetcher;
    }


    public ProductListResponse execute() throws Exception {
        return this.fetcher.Fetch();
    }
}
