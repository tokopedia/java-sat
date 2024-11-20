package io.github.ptsat.digitalb2bclient.entity;

public class ResponseData {
    private String type;
    private String id;
    private ResponseAttributes attributes;

    public String getType() {
        return type;
    }

    public void setType(String value) {
        this.type = value;
    }

    public String getID() {
        return id;
    }

    public void setID(String value) {
        this.id = value;
    }

    public ResponseAttributes getAttributes() {
        return attributes;
    }

    public void setAttributes(ResponseAttributes value) {
        this.attributes = value;
    }
}
