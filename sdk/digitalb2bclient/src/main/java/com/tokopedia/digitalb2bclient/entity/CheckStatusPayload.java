package com.tokopedia.digitalb2bclient.entity;

import java.util.Map;

public class CheckStatusPayload {

    private String request_id;
    private Map<String, String> headers;

    public CheckStatusPayload(String requestId, Map<String, String> headers) {
        this.request_id = requestId;
        this.headers = headers;
    }

    public String getRequestId() {
        return this.request_id;
    }

    public void setRequestId(String requestId) {
        this.request_id = requestId;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public void setHeaders(Map<String, String> headers) {
        this.headers = headers;
    }

}
