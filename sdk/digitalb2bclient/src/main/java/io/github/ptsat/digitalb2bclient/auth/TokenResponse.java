package io.github.ptsat.digitalb2bclient.auth;

public class TokenResponse {

    private String access_token;
    private String event_code;
    private long expires_in;
    private String last_login_type;
    private boolean sq_check;
    private String token_type;
    private String error;
    private String error_description;

    private long expiresInUnixMillis;

    public boolean isSq_check() {
        return this.sq_check;
    }

    public String getError() {
        return this.error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getError_description() {
        return this.error_description;
    }

    public void setError_description(String error_description) {
        this.error_description = error_description;
    }

    public String getAccess_token() {
        return access_token;
    }

    public void setAccess_token(String value) {
        this.access_token = value;
    }

    public String getEvent_code() {
        return event_code;
    }

    public void setEvent_code(String value) {
        this.event_code = value;
    }

    public long getExpires_in() {
        return expires_in;
    }

    public void setExpires_in(long value) {
        this.expires_in = value;
        this.expiresInUnixMillis = System.currentTimeMillis()+(value*1000);
    }

    public boolean isExpired(){
        return System.currentTimeMillis() > this.expiresInUnixMillis;
    }

    public String getLast_login_type() {
        return last_login_type;
    }

    public void setLast_login_type(String value) {
        this.last_login_type = value;
    }

    public boolean getSqCheck() {
        return sq_check;
    }

    public void setSq_check(boolean value) {
        this.sq_check = value;
    }

    public String getToken_type() {
        return token_type;
    }

    public void setToken_type(String value) {
        this.token_type = value;
    }
}
