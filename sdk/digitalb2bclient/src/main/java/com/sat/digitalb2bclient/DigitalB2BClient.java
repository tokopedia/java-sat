package com.sat.digitalb2bclient;

import com.sat.digitalb2bclient.entity.*;

public interface DigitalB2BClient {
    public CheckOutResponse doCheckOut(CheckOutRequest req) throws Exception;

    public CheckStatusResponse doCheckStatus(String requestID) throws Exception;

    public InquiryResponse doInquiry(InquiryRequest req) throws Exception;

    public CallbackResponse getCallback(CallbackRequest req) throws Exception;

    public ProductListResponse getProductList() throws Exception;

    public CheckBalanceResponse getBalance() throws Exception;
}
