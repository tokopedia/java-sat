package io.github.ptsat.digitalb2bclient.entity;

public class RequestData {
    private String type;
    private String id;
    private RequestAttributes attributes;

    public RequestData(String type, String id, RequestAttributes attributes) {
        this.type = type;
        this.id = id;
        this.attributes = attributes;
    }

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

    public RequestAttributes getAttributes() {
        return attributes;
    }

    public void setAttributes(RequestAttributes value) {
        this.attributes = value;
    }
}
