package io.github.ptsat.digitalb2bclient.entity;

public class CheckOutRequest {
    private final String type = "order";
    private String id;
    private String productCode;
    private String clientNumber;
    private Field[] fields;
    private long amount;
    private String downlineKey;
    private String token;

    public CheckOutRequest(
            String id,
            String productCode,
            String clientNumber,
            long amount,
            Field[] fields,
            String downlineKey) {
        this.id = id;
        this.productCode = productCode;
        this.clientNumber = clientNumber;
        this.amount = amount;
        this.fields = fields;
        this.downlineKey = downlineKey;
    }

    public Request generateRequest() {
        RequestAttributes attributes = new RequestAttributes(
                this.getProductCode(),
                this.getClientNumber(),
                this.getAmount(),
                this.getFields(),
                this.getDownlineKey());
        RequestData data = new RequestData(type, this.getId(), attributes);
        return new Request(data);
    }

    public String getDownlineKey() {
        return downlineKey;
    }

    public void setDownlineKey(String downlineKey) {
        this.downlineKey = downlineKey;
    }

    public String getType() {
        return this.type;
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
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

    public long getAmount() {
        return this.amount;
    }

    public void setAmount(long amount) {
        this.amount = amount;
    }

    public Field[] getFields() {
        return this.fields;
    }

    public void setFields(Field[] fields) {
        this.fields = fields;
    }

}
