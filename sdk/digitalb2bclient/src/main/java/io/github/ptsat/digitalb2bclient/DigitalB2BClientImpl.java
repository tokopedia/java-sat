package io.github.ptsat.digitalb2bclient;

import io.github.ptsat.digitalb2bclient.entity.*;
import io.github.ptsat.digitalb2bclient.auth.Auth;
import io.github.ptsat.digitalb2bclient.balance.CheckBalance;
import io.github.ptsat.digitalb2bclient.balance.CheckBalanceFetcherImpl;
import io.github.ptsat.digitalb2bclient.callback.Callback;
import io.github.ptsat.digitalb2bclient.checkout.CheckOut;
import io.github.ptsat.digitalb2bclient.checkout.CheckOutFetcherImpl;
import io.github.ptsat.digitalb2bclient.checkstatus.CheckStatus;
import io.github.ptsat.digitalb2bclient.checkstatus.CheckStatusFetcherImpl;
import io.github.ptsat.digitalb2bclient.crypto.CryptoKey;
import io.github.ptsat.digitalb2bclient.crypto.signature.DigitalSignature;
import io.github.ptsat.digitalb2bclient.entity.*;
import io.github.ptsat.digitalb2bclient.httpclient.APIHttpClient;
import io.github.ptsat.digitalb2bclient.config.Config;
import io.github.ptsat.digitalb2bclient.inquiry.Inquiry;
import io.github.ptsat.digitalb2bclient.inquiry.InquiryFetcherImpl;
import io.github.ptsat.digitalb2bclient.productlist.ProductList;
import io.github.ptsat.digitalb2bclient.productlist.ProductListFetcherImpl;

import java.net.http.HttpClient;

public class DigitalB2BClientImpl implements DigitalB2BClient {
    private final CheckStatus checkStatus;
    private final CheckOut checkout;
    private final Inquiry inquiry;
    private final Callback callback;
    private final ProductList productList;
    private final CheckBalance checkBalance;

    private final Auth auth;
    private final DigitalSignature signature;

    public DigitalB2BClientImpl(
            DigitalSignature digitalSignature,
            Config config,
            HttpClient client,
            Auth auth
    )throws Exception{

        this.auth = auth;
        this.signature = digitalSignature;

        CheckStatusFetcherImpl checkStatusFetcher = new CheckStatusFetcherImpl(config.getBaseURL(),client,auth);
        CheckOutFetcherImpl checkOutFetcher = new CheckOutFetcherImpl(config.getBaseURL(), client,auth);
        InquiryFetcherImpl inquiryFetcher = new InquiryFetcherImpl(config.getBaseURL(), client,auth);
        ProductListFetcherImpl productListFetcher = new ProductListFetcherImpl(config.getBaseURL(), client,auth);
        CheckBalanceFetcherImpl checkBalanceFetcher = new CheckBalanceFetcherImpl(config.getBaseURL(), client,auth);
        this.checkStatus = new CheckStatus( this.signature, checkStatusFetcher);
        this.checkout = new CheckOut( this.signature, checkOutFetcher);
        this.inquiry = new Inquiry( inquiryFetcher);
        this.callback = new Callback(this.signature);
        this.productList = new ProductList( productListFetcher);
        this.checkBalance = new CheckBalance( checkBalanceFetcher);
    }

    public DigitalB2BClientImpl(Config config, HttpClient httpClient) throws Exception {
        this(
            new DigitalSignature(
                DigitalSignature.PADDING_TYPE_PSS,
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
        return this.productList.execute();
    }

    @Override
    public CheckBalanceResponse getBalance() throws Exception {
        return this.checkBalance.execute();
    }
}
