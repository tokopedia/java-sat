package io.github.ptsat.digitalb2bclient.entity;

import java.util.Map;

public class CheckBalancePayload {
    private Map<String, String> headers;

    public CheckBalancePayload(Map<String, String> headers) {
        this.headers = headers;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public void setHeaders(Map<String, String> headers) {
        this.headers = headers;
    }
}
