package com.sat.digitalb2bclient.productlist;

import com.sat.digitalb2bclient.entity.ProductListResponse;

public interface ProductListFetcher {
    ProductListResponse Fetch() throws Exception;
}
