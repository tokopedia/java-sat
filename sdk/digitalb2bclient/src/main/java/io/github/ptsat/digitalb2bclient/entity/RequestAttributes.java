package io.github.ptsat.digitalb2bclient.entity;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class RequestAttributes {
    private String productCode;
    private String clientNumber;
    private long amount;
    private Field[] fields;
    private String downlineKey;

    public RequestAttributes(String productCode, String clientNumber, long amount, Field[] fields, String downlineKey) {
        this.productCode = productCode;
        this.clientNumber = clientNumber;
        this.amount = amount;
        this.fields = fields;
        this.downlineKey = downlineKey;
    }

    public String getDownlineKey() {
        return downlineKey;
    }

    public void setDownlineKey(String downlineKey) {
        this.downlineKey = downlineKey;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String value) {
        this.productCode = value;
    }

    public String getClientNumber() {
        return clientNumber;
    }

    public void setClientNumber(String value) {
        this.clientNumber = value;
    }

    public long getAmount() {
        return amount;
    }

    public void setAmount(long value) {
        this.amount = value;
    }

    public Field[] getFields() {
        return fields;
    }

    public void setFields(Field[] value) {
        this.fields = value;
    }
}
