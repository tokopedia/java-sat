package io.github.ptsat.digitalb2bclient.checkout;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.ptsat.digitalb2bclient.entity.Request;
import io.github.ptsat.digitalb2bclient.crypto.signature.DigitalSignature;
import io.github.ptsat.digitalb2bclient.crypto.signature.DigitalSignatureSignResponse;
import io.github.ptsat.digitalb2bclient.entity.CheckOutPayload;
import io.github.ptsat.digitalb2bclient.entity.CheckOutRequest;
import io.github.ptsat.digitalb2bclient.entity.CheckOutResponse;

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