package io.github.ptsat.digitalb2bclient.entity;

import com.fasterxml.jackson.databind.ObjectMapper;

public class CheckBalanceResponse {
    private String raw;
    private ResponseBalanceData data;
    private Error[] errors;
    private CheckBalancePayload payload;

    public CheckBalanceResponse(){}
    public CheckBalanceResponse(String raw_response) throws Exception {
        this.raw = raw_response;
        ObjectMapper objectMapper = new ObjectMapper();
        CheckBalanceResponse resp  = objectMapper.readValue(raw_response, CheckBalanceResponse.class);
        this.setData(resp.getData());
        this.setErrors(resp.getErrors());
    }

    public String getRaw() {
        return this.raw;
    }

    public void setRaw(String raw) {
        this.raw = raw;
    }

    public CheckBalancePayload getPayload() {
        return this.payload;
    }

    public void setPayload(CheckBalancePayload payload) {
        this.payload = payload;
    }

    public Error[] getErrors() {
        return this.errors;
    }

    public void setErrors(Error[] errors) {
        this.errors = errors;
    }

    public ResponseBalanceData getData() {
        return data;
    }

    public boolean isError(){
        return this.errors != null && this.errors.length > 0;
    }

    public void setData(ResponseBalanceData value) {
        this.data = value;
    }
}
