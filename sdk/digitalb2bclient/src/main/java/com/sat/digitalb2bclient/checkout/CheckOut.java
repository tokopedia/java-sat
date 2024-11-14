package com.sat.digitalb2bclient.checkout;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sat.digitalb2bclient.entity.Request;
import com.sat.digitalb2bclient.crypto.signature.DigitalSignature;
import com.sat.digitalb2bclient.crypto.signature.DigitalSignatureSignResponse;
import com.sat.digitalb2bclient.entity.CheckOutPayload;
import com.sat.digitalb2bclient.entity.CheckOutRequest;
import com.sat.digitalb2bclient.entity.CheckOutResponse;

public class CheckOut {
    private DigitalSignature signer;
    private CheckOutFetcher fetcher;

    public CheckOut(
            DigitalSignature signer,
            CheckOutFetcher fetcher) throws Exception {
        this.signer = signer;
        this.fetcher = fetcher;
    }

    public CheckOutPayload getPayload(CheckOutRequest req) throws Exception {
        Request request = req.generateRequest();
        ObjectMapper objectMapper = new ObjectMapper();
        String jsonPayload = objectMapper.writeValueAsString(request);
        DigitalSignatureSignResponse resp = this.signer.Sign(jsonPayload);
        return new CheckOutPayload(jsonPayload, resp.signature);
    }

    public CheckOutResponse execute(CheckOutPayload payload) throws Exception {
        return this.fetcher.Fetch(payload);
    }
}