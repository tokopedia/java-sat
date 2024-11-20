package io.github.ptsat.digitalb2bclient.entity;

public class ResponseProductData {
    private String type;
    private String id;
    private ResponseProductAttributes attributes;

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

    public ResponseProductAttributes getAttributes() {
        return attributes;
    }

    public void setAttributes(ResponseProductAttributes attributes) {
        this.attributes = attributes;
    }
}
