package io.github.ptsat.digitalb2bclient.entity;

public class CallbackRequest {
    private String signature;
    private String raw;

    public CallbackRequest(String signature, String raw) {
        this.signature = signature;
        this.raw = raw;
    }

    public String getSignature() {
        return this.signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public String getRaw() {
        return this.raw;
    }

    public void setRaw(String raw) {
        this.raw = raw;
    }

}
