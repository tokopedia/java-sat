package com.example.demo;

import com.tokopedia.auth.Auth;
import com.tokopedia.digitalb2bclient.DigitalB2BClientImpl;
import com.tokopedia.digitalb2bclient.entity.ProductListRequest;
import com.tokopedia.digitalb2bclient.entity.ProductListResponse;
import com.tokopedia.digitalb2bclient.httpclient.APIHttpClient;
import com.tokopedia.digitalb2bclient.config.Config;
import okhttp3.OkHttpClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductListController {
        @GetMapping("/product-list")

        public ProductListResponse index() throws Exception {

                DigitalB2BClientImpl client = SATClient.getInstance();
                ProductListResponse productListResponse =  client.getProductList();
                return productListResponse;
        }
}
