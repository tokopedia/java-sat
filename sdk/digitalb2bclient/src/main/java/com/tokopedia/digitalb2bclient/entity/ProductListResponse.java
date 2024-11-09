package com.tokopedia.digitalb2bclient.entity;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

public class ProductListResponse {
    private ResponseProductData[] data;
    private Error[] errors;
    private String raw;

    public ProductListResponse() {
    }

    public ProductListResponse(String raw_response) throws Exception {
        this.raw = raw_response;
        ObjectMapper objectMapper = new ObjectMapper();
        ProductListResponse resp = objectMapper.readValue(raw_response, ProductListResponse.class);
        this.setData(resp.getData());
        this.setErrors(resp.getErrors());
    }

    public ResponseProductData[] getData() {
        return data;
    }

    public void setData(ResponseProductData[] data) {
        this.data = data;
    }

    public void setErrors(Error[] errors) {
        this.errors = errors;
    }


    public Error[] getErrors() {
        return this.errors;
    }

    public String getRaw() {
        return raw;
    }

    public void setRaw(String raw) {
        this.raw = raw;
    }
}
