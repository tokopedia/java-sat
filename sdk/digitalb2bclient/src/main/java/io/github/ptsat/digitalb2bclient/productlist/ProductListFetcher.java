package io.github.ptsat.digitalb2bclient.productlist;

import io.github.ptsat.digitalb2bclient.entity.ProductListResponse;

public interface ProductListFetcher {
    ProductListResponse Fetch() throws Exception;
}
