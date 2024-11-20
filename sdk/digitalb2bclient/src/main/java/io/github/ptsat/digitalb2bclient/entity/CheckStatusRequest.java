package io.github.ptsat.digitalb2bclient.entity;

public class CheckStatusRequest {
    private String id;
    private String token;

    public CheckStatusRequest(String id) {
        this.id = id;
    }

    public String getRequestId() {
        return this.id;
    }

    public void setRequestId(String requestId) {
        this.id = requestId;
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String token) {
        this.token = token;
    }

}
