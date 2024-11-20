package io.github.ptsat.digitalb2bclient.entity;

public class ResponseBalanceData {
    private String type;
    private String id;
    private ResponseBalanceAttributes attributes;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public ResponseBalanceAttributes getAttributes() {
        return attributes;
    }

    public void setAttributes(ResponseBalanceAttributes attributes) {
        this.attributes = attributes;
    }
}
