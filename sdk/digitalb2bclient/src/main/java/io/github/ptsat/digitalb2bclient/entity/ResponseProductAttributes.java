package io.github.ptsat.digitalb2bclient.entity;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class ResponseProductAttributes {
    private String status;
    private Boolean isInquiry;
    private long price;
    private String productName;

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public long getPrice() {
        return this.price;
    }

    public void setPrice(long price) {
        this.price = price;
    }

    public String getProductName() {
        return this.productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Boolean getIsInquiry() {
        return this.isInquiry;
    }

    public void setIsInquiry(Boolean isInquiry) {
        this.isInquiry = isInquiry;
    }
}
