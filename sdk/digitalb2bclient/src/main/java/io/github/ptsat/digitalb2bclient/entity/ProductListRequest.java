package io.github.ptsat.digitalb2bclient.entity;

public class ProductListRequest {
    private String token;

    public ProductListRequest(String token) {
        this.token = token;
    }

    public String getToken() {
        return this.token;
    }
}
