package io.github.ptsat.digitalb2bclient.entity;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class ResponseAttributes {
    private long adminFee;
    private String clientName;
    private String clientNumber;
    private String errorCode;
    private String errorDetail;
    private Object fields;
    private String fulfilledAt;
    private Field[] fulfillmentResult;
    private Field[] inquiryResult;
    private long partnerFee;
    private String productCode;
    private long salesPrice;
    private long basePrice;
    private String serialNumber;
    private String status;
    private String voucherCode;
    private String meterID;

    public long getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(long basePrice) {
        this.basePrice = basePrice;
    }

    public String getMeterID() {
        return this.meterID;
    }

    public void setMeterID(String meterID) {
        this.meterID = meterID;
    }

    public long getAdminFee() {
        return adminFee;
    }

    public void setAdminFee(long value) {
        this.adminFee = value;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String value) {
        this.clientName = value;
    }

    public String getClientNumber() {
        return clientNumber;
    }

    public void setClientNumber(String value) {
        this.clientNumber = value;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String value) {
        this.errorCode = value;
    }

    public String getErrorDetail() {
        return errorDetail;
    }

    public void setErrorDetail(String value) {
        this.errorDetail = value;
    }

    public Object getFields() {
        return fields;
    }

    public void setFields(Object value) {
        this.fields = value;
    }

    public String getFulfilledAt() {
        return fulfilledAt;
    }

    public void setFulfilledAt(String value) {
        this.fulfilledAt = value;
    }

    public Field[] getFulfillmentResult() {
        return fulfillmentResult;
    }

    public void setFulfillmentResult(Field[] value) {
        this.fulfillmentResult = value;
    }

    public long getPartnerFee() {
        return partnerFee;
    }

    public void setPartnerFee(long value) {
        this.partnerFee = value;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String value) {
        this.productCode = value;
    }

    public long getSalesPrice() {
        return salesPrice;
    }

    public void setSalesPrice(long value) {
        this.salesPrice = value;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String value) {
        this.serialNumber = value;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String value) {
        this.status = value;
    }

    public String getVoucherCode() {
        return voucherCode;
    }

    public void setVoucherCode(String value) {
        this.voucherCode = value;
    }

    public Field[] getInquiryResult() {
        return this.inquiryResult;
    }

    public void setInquiryResult(Field[] inquiryResult) {
        this.inquiryResult = inquiryResult;
    }
}