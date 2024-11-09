package com.tokopedia.digitalb2bclient.productlist;

import com.tokopedia.digitalb2bclient.entity.ProductListPayload;
import com.tokopedia.digitalb2bclient.entity.ProductListResponse;

public interface ProductListFetcher {
    ProductListResponse Fetch(ProductListPayload payload) throws Exception;
}
