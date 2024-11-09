package com.tokopedia.digitalb2bclient.entity;

import com.fasterxml.jackson.databind.ObjectMapper;

public class CallbackResponse {
    private String raw;
    private ResponseData data;
    private Error[] errors;

    public CallbackResponse() {
    }

    public CallbackResponse(String raw_response) throws Exception {
        this.raw = raw_response;
        ObjectMapper objectMapper = new ObjectMapper();
        CallbackResponse resp = objectMapper.readValue(raw_response, CallbackResponse.class);
        this.setData(resp.getData());
        this.setErrors(resp.getErrors());
    }

    public String getRaw() {
        return this.raw;
    }

    public void setRaw(String raw) {
        this.raw = raw;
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
