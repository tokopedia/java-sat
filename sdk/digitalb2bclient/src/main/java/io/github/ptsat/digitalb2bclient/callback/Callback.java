package io.github.ptsat.digitalb2bclient.callback;

import io.github.ptsat.digitalb2bclient.entity.CallbackResponse;
import io.github.ptsat.digitalb2bclient.crypto.signature.DigitalSignature;
import io.github.ptsat.digitalb2bclient.entity.CallbackRequest;

public class Callback {
    private DigitalSignature signer;

    public Callback(DigitalSignature signer) {
        this.signer = signer;
    }

    public CallbackResponse execute(CallbackRequest req) throws Exception {
        CallbackResponse resp = new CallbackResponse(req.getRaw());
        if (req.getSignature() == null || req.getSignature().isEmpty()) {
            return resp;
        }

        if (!this.signer.Verify(req.getSignature(), req.getRaw())) {
            throw new Exception("Signature verification failed");
        }

        return resp;
    }

    public CallbackResponse execute(String rawBody, String signature) throws Exception {
        return execute(new CallbackRequest(signature,rawBody));
    }
}
