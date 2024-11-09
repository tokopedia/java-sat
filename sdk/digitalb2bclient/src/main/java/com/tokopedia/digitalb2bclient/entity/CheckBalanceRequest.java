package com.tokopedia.digitalb2bclient.entity;

public class CheckBalanceRequest {
    private String token;

    public CheckBalanceRequest(String token) {
        this.token = token;
    }

    public String getToken() {
        return this.token;
    }
}
