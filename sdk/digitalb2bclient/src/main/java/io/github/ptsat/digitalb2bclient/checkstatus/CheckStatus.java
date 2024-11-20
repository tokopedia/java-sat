package io.github.ptsat.digitalb2bclient.checkstatus;

import io.github.ptsat.digitalb2bclient.crypto.signature.DigitalSignature;
import io.github.ptsat.digitalb2bclient.entity.CheckStatusPayload;
import io.github.ptsat.digitalb2bclient.entity.CheckStatusRequest;
import io.github.ptsat.digitalb2bclient.entity.CheckStatusResponse;

public class CheckStatus {
    private DigitalSignature signer;
    private CheckStatusFetcher fetcher;

    public CheckStatus(
            DigitalSignature signer,
            CheckStatusFetcher fetcher
    ) {
        this.signer = signer;
        this.fetcher = fetcher;
    }

    public CheckStatusPayload getPayload(CheckStatusRequest req) {
        return new CheckStatusPayload(
                req.getRequestId());
    }

    public CheckStatusResponse execute(CheckStatusPayload payload) throws Exception {
        CheckStatusResponse resp = this.fetcher.Fetch(payload);
        if (resp.getSignature() == null || resp.getSignature().isEmpty()) {
            return resp;
        }

        if (!this.signer.Verify(resp.getSignature(), resp.getRawResponse())) {
            throw new Exception("Signature verification failed");
        }

        return resp;
    }
}
