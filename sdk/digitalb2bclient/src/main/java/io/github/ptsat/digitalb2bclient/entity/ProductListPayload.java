package io.github.ptsat.digitalb2bclient.entity;

import java.util.Map;

public class ProductListPayload {
    private Map<String, String> headers;

    public ProductListPayload(Map<String, String> headers) {
        this.headers = headers;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }
}
