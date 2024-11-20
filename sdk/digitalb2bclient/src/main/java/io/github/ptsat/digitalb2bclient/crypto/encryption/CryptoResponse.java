package io.github.ptsat.digitalb2bclient.crypto.encryption;

public class CryptoResponse {

    private String key;

    private String payload;

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }
}
