package io.github.ptsat.digitalb2bclient.entity;

import com.fasterxml.jackson.databind.ObjectMapper;

public class CheckStatusResponse {
    private String signature;
    private String raw;
    private ResponseData data;
    private Error[] errors;
    private CheckStatusPayload payload;

    public CheckStatusResponse() {
    }

    public CheckStatusResponse(String signature, String raw_response) throws Exception {
        this.signature = signature;
        this.raw = raw_response;
        ObjectMapper objectMapper = new ObjectMapper();
        CheckStatusResponse resp = objectMapper.readValue(raw_response, CheckStatusResponse.class);
        this.setData(resp.getData());
        this.setErrors(resp.getErrors());
    }

    public String getRaw() {
        return this.raw;
    }

    public void setRaw(String raw) {
        this.raw = raw;
    }

    public CheckStatusPayload getPayload() {
        return this.payload;
    }

    public void setPayload(CheckStatusPayload payload) {
        this.payload = payload;
    }

    public String getRawResponse() {
        return this.raw;
    }

    public void setRawResponse(String rawResponse) {
        this.raw = rawResponse;
    }

    public String getSignature() {
        return this.signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public Error[] getErrors() {
        return this.errors;
    }

    public void setErrors(Error[] errors) {
        this.errors = errors;
    }

    public ResponseData getData() {
        return data;
    }

    public void setData(ResponseData value) {
        this.data = value;
    }
}
