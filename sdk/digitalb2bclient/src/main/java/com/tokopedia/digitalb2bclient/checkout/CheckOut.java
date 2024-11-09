package com.tokopedia.digitalb2bclient.checkout;

import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tokopedia.crypto.signature.DigitalSignature;
import com.tokopedia.crypto.signature.DigitalSignatureSignResponse;
import com.tokopedia.digitalb2bclient.entity.CheckOutPayload;
import com.tokopedia.digitalb2bclient.entity.CheckOutRequest;
import com.tokopedia.digitalb2bclient.entity.CheckOutResponse;
import com.tokopedia.digitalb2bclient.entity.Header;
import com.tokopedia.digitalb2bclient.entity.Request;

public class CheckOut {
    private String version;
    private DigitalSignature signer;
    private CheckOutFetcher fetcher;

    public CheckOut(
            String version,
            DigitalSignature signer,
            CheckOutFetcher fetcher) throws Exception {
        this.version = version;
        this.signer = signer;
        this.fetcher = fetcher;
    }

    public CheckOutPayload getPayload(CheckOutRequest req) throws Exception {
        Request request = req.generateRequest();
        ObjectMapper objectMapper = new ObjectMapper();
        String jsonPayload = objectMapper.writeValueAsString(request);
        DigitalSignatureSignResponse resp = this.signer.Sign(jsonPayload);
        Map<String, String> headers = generateHeaders(req, resp);
        return new CheckOutPayload(jsonPayload, resp.signature, headers);
    }

    private Map<String, String> generateHeaders(CheckOutRequest req, DigitalSignatureSignResponse dsign) {
        Map<String, String> headers = Header.generateCommonHeaders(
                req.getToken(),
                version);
        headers.put(Header.SIGNATURE, dsign.signature);
        return headers;
    }

    public CheckOutResponse execute(CheckOutPayload payload) throws Exception {
        return this.fetcher.Fetch(payload);
    }
}