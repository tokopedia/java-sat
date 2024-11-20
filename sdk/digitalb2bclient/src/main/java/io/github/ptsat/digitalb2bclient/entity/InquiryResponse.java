package io.github.ptsat.digitalb2bclient.entity;

import com.fasterxml.jackson.databind.ObjectMapper;

public class InquiryResponse {
    private String raw;
    private ResponseData data;
    private Error[] errors;
    private InquiryPayload payload;

    public InquiryResponse() {
    }

    public InquiryResponse(String raw_response) throws Exception {
        this.raw = raw_response;
        ObjectMapper objectMapper = new ObjectMapper();
        InquiryResponse resp = objectMapper.readValue(raw_response, InquiryResponse.class);
        this.setData(resp.getData());
        this.setErrors(resp.getErrors());
    }

    public String getRaw() {
        return this.raw;
    }

    public void setRaw(String raw) {
        this.raw = raw;
    }

    public InquiryPayload getPayload() {
        return this.payload;
    }

    public void setPayload(InquiryPayload payload) {
        this.payload = payload;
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
