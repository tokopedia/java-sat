package io.github.ptsat.digitalb2bclient.entity;

import com.fasterxml.jackson.databind.ObjectMapper;

public class CheckOutResponse {
    private ResponseData data;
    private Error[] errors;
    private CheckOutPayload payload;

    public CheckOutResponse() {
    }

    public CheckOutResponse(String response) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        CheckOutResponse resp = objectMapper.readValue(response, CheckOutResponse.class);
        this.setData(resp.getData());
        this.setErrors(resp.getErrors());
    }

    public CheckOutPayload getPayload() {
        return this.payload;
    }

    public void setPayload(CheckOutPayload payload) {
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
