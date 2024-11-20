package io.github.ptsat.digitalb2bclient.entity;

public class InquiryRequest {
    private final String type = "inquiry";
    private String productCode;
    private String clientNumber;
    private Field[] fields;
    private String token;
    private String downlineKey;

    public InquiryRequest( String productCode, String clientNumber, Field[] fields, String downlineKey) {
        this.productCode = productCode;
        this.clientNumber = clientNumber;
        this.fields = fields;
        this.downlineKey = downlineKey;
    }

    public Request generateRequest() {
        RequestAttributes attributes = new RequestAttributes(
                this.getProductCode(),
                this.getClientNumber(),
                0,
                this.getFields(),
                this.getDownlineKey());
        RequestData data = new RequestData(type, "", attributes);
        return new Request(data);
    }

    public String getDownlineKey() {
        return downlineKey;
    }

    public void setDownlineKey(String downlineKey) {
        this.downlineKey = downlineKey;
    }

    public String getProductCode() {
        return this.productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getClientNumber() {
        return this.clientNumber;
    }

    public void setClientNumber(String clientNumber) {
        this.clientNumber = clientNumber;
    }

    public Field[] getFields() {
        return this.fields;
    }

    public void setFields(Field[] fields) {
        this.fields = fields;
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String token) {
        this.token = token;
    }

}
