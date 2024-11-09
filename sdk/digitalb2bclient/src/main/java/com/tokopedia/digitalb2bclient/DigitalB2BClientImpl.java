package com.tokopedia.digitalb2bclient;

import com.tokopedia.crypto.CryptoKey;
import com.tokopedia.crypto.signature.DigitalSignature;
import com.tokopedia.digitalb2bclient.auth.Auth;
import com.tokopedia.digitalb2bclient.balance.CheckBalance;
import com.tokopedia.digitalb2bclient.balance.CheckBalanceFetcherImpl;
import com.tokopedia.digitalb2bclient.callback.Callback;
import com.tokopedia.digitalb2bclient.checkout.CheckOut;
import com.tokopedia.digitalb2bclient.checkout.CheckOutFetcherImpl;
import com.tokopedia.digitalb2bclient.checkstatus.CheckStatus;
import com.tokopedia.digitalb2bclient.checkstatus.CheckStatusFetcherImpl;
import com.tokopedia.digitalb2bclient.entity.*;
import com.tokopedia.digitalb2bclient.httpclient.APIHttpClient;
import com.tokopedia.digitalb2bclient.config.Config;
import com.tokopedia.digitalb2bclient.inquiry.Inquiry;
import com.tokopedia.digitalb2bclient.inquiry.InquiryFetcherImpl;
import com.tokopedia.digitalb2bclient.productlist.ProductList;
import com.tokopedia.digitalb2bclient.productlist.ProductListFetcherImpl;
import com.tokopedia.digitalb2bclient.utils.Version;

import okhttp3.OkHttpClient;

public class DigitalB2BClientImpl implements DigitalB2BClient {
    private final CheckStatus checkStatus;
    private final CheckOut checkout;
    private final Inquiry inquiry;
    private final Callback callback;
    private final ProductList productList;
    private final CheckBalance checkBalance;

    private final Auth auth;

    private final DigitalSignature signature;
    private OkHttpClient httpClient;

    public DigitalB2BClientImpl(
            DigitalSignature digitalSignature,
            Config config,
            OkHttpClient client,
            Auth auth
    )throws Exception{
        Version version = new Version();

        this.auth = auth;
        this.signature = digitalSignature;

        CheckStatusFetcherImpl checkStatusFetcher = new CheckStatusFetcherImpl(config.getBaseURL(),client);
        CheckOutFetcherImpl checkOutFetcher = new CheckOutFetcherImpl(config.getBaseURL(), client);
        InquiryFetcherImpl inquiryFetcher = new InquiryFetcherImpl(config.getBaseURL(), client);
        ProductListFetcherImpl productListFetcher = new ProductListFetcherImpl(config.getBaseURL(), client);
        CheckBalanceFetcherImpl checkBalanceFetcher = new CheckBalanceFetcherImpl(config.getBaseURL(), client);
        this.checkStatus = new CheckStatus(version.current, this.signature, checkStatusFetcher);
        this.checkout = new CheckOut(version.current, this.signature, checkOutFetcher);
        this.inquiry = new Inquiry(version.current, inquiryFetcher);
        this.callback = new Callback(this.signature);
        this.productList = new ProductList(version.current, productListFetcher);
        this.checkBalance = new CheckBalance(version.current, checkBalanceFetcher);
    }

    public DigitalB2BClientImpl(Config config,OkHttpClient httpClient) throws Exception {
        this(
            new DigitalSignature(
                "PSS",
                CryptoKey.getPrivateKey(config.getPrivateKey()),
                CryptoKey.getPublicKey(config.getPublicKey())
            ),
            config,
            httpClient,
            new Auth(config,httpClient));
    }
    public DigitalB2BClientImpl(Config config) throws Exception {
        this(config,APIHttpClient.buildHttpClient(config));
    }


    @Override
    public CheckOutResponse doCheckOut(CheckOutRequest req) throws Exception {
        req.setToken(this.auth.getAccessToken());
        CheckOutPayload payload = this.checkout.getPayload(req);
        CheckOutResponse resp = this.checkout.execute(payload);
        resp.setPayload(payload);
        return resp;
    }

    @Override
    public CheckStatusResponse doCheckStatus(String requestID) throws Exception {
        CheckStatusRequest request = new CheckStatusRequest(requestID);
        request.setToken(this.auth.getAccessToken());
        CheckStatusPayload payload = this.checkStatus.getPayload(new CheckStatusRequest(requestID));
        CheckStatusResponse resp = this.checkStatus.execute(payload);
        resp.setPayload(payload);
        return resp;
    }

    @Override
    public InquiryResponse doInquiry(InquiryRequest req) throws Exception {
        req.setToken(this.auth.getAccessToken());
        InquiryPayload payload = this.inquiry.getPayload(req);
        InquiryResponse resp = this.inquiry.execute(payload);
        resp.setPayload(payload);
        return resp;
    }

    @Override
    public CallbackResponse getCallback(CallbackRequest req) throws Exception {
        return this.callback.execute(req);
    }

    @Override
    public ProductListResponse getProductList() throws Exception {
        String token = this.auth.getAccessToken();
        ProductListPayload payload = this.productList.getPayload(new ProductListRequest(token));
        return this.productList.execute(payload);
    }

    @Override
    public CheckBalanceResponse getBalance() throws Exception {
        String token = this.auth.getAccessToken();
        CheckBalancePayload payload = this.checkBalance.getPayload(new CheckBalanceRequest(token));
        return this.checkBalance.execute(payload);
    }
}
