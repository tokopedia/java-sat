package com.tokopedia.digitalb2bclient.entity;

import java.util.Map;

public class CheckOutPayload {
    private String payload;
    private String signature;
    private Map<String, String> headers;

    public CheckOutPayload(String payload, String signature, Map<String, String> headers) {
        this.payload = payload;
        this.signature = signature;
        this.headers = headers;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public void setHeaders(Map<String, String> headers) {
        this.headers = headers;
    }

    public String getPayload() {
        return this.payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }

    public String getSignature() {
        return this.signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

}
