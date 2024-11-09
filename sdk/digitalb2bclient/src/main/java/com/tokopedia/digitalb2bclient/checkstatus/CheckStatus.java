package com.tokopedia.digitalb2bclient.checkstatus;

import java.util.Map;

import com.tokopedia.crypto.signature.DigitalSignature;
import com.tokopedia.digitalb2bclient.entity.CheckStatusPayload;
import com.tokopedia.digitalb2bclient.entity.CheckStatusRequest;
import com.tokopedia.digitalb2bclient.entity.CheckStatusResponse;
import com.tokopedia.digitalb2bclient.entity.Header;

public class CheckStatus {
    private String version;
    private DigitalSignature signer;
    private CheckStatusFetcher fetcher;

    public CheckStatus(
            String version,
            DigitalSignature signer,
            CheckStatusFetcher fetcher) {
        this.version = version;
        this.signer = signer;
        this.fetcher = fetcher;
    }

    public CheckStatusPayload getPayload(CheckStatusRequest req) {
        return new CheckStatusPayload(
                req.getRequestId(),
                generateHeaders(req));
    }

    private Map<String, String> generateHeaders(CheckStatusRequest req) {
        return Header.generateCommonHeaders(
                req.getToken(),
                version);
    }

    public CheckStatusResponse execute(CheckStatusPayload payload) throws Exception {
        CheckStatusResponse resp = this.fetcher.Fetch(payload);
        if (resp.getSignature() == null || resp.getSignature() == "") {
            return resp;
        }

        if (!this.signer.Verify(resp.getSignature(), resp.getRawResponse())) {
            throw new Exception("Signature verification failed");
        }

        return resp;
    }
}
