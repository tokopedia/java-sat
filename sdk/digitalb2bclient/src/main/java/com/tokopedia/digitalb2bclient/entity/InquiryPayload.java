package com.tokopedia.digitalb2bclient.entity;

import java.util.Map;

public class InquiryPayload {
    private String payload;
    private Map<String, String> headers;

    public InquiryPayload(String payload, Map<String, String> headers) {
        this.headers = headers;
        this.payload = payload;
    }

    public String getPayload() {
        return this.payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public void setHeaders(Map<String, String> headers) {
        this.headers = headers;
    }

}
