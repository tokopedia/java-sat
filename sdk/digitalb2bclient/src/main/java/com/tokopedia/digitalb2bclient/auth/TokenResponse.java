package com.tokopedia.digitalb2bclient.auth;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class TokenResponse {

    private String accessToken;
    private String eventCode;
    private long expiresIn;
    private String lastLoginType;
    private boolean sqCheck;
    private String tokenType;
    private String error;
    private String errorDescription;

    public boolean isSqCheck() {
        return this.sqCheck;
    }

    public String getError() {
        return this.error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getErrorDescription() {
        return this.errorDescription;
    }

    public void setErrorDescription(String errorDescription) {
        this.errorDescription = errorDescription;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String value) {
        this.accessToken = value;
    }

    public String getEventCode() {
        return eventCode;
    }

    public void setEventCode(String value) {
        this.eventCode = value;
    }

    public long getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(long value) {
        this.expiresIn = value;
    }

    public String getLastLoginType() {
        return lastLoginType;
    }

    public void setLastLoginType(String value) {
        this.lastLoginType = value;
    }

    public boolean getSqCheck() {
        return sqCheck;
    }

    public void setSqCheck(boolean value) {
        this.sqCheck = value;
    }

    public String getTokenType() {
        return tokenType;
    }

    public void setTokenType(String value) {
        this.tokenType = value;
    }
}
