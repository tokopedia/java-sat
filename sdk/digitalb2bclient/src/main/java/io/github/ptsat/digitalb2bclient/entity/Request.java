package io.github.ptsat.digitalb2bclient.entity;

public class Request {
    private RequestData data;

    public Request(RequestData data) {
        this.data = data;
    }

    public RequestData getData() {
        return data;
    }

    public void setData(RequestData value) {
        this.data = value;
    }
}
