package com.example.demo;

import io.github.ptsat.digitalb2bclient.DigitalB2BClientImpl;
import io.github.ptsat.digitalb2bclient.entity.ProductListResponse;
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
