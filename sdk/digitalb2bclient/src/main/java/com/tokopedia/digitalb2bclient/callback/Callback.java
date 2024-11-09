package com.tokopedia.digitalb2bclient.callback;

import com.tokopedia.crypto.signature.DigitalSignature;
import com.tokopedia.digitalb2bclient.entity.CallbackRequest;
import com.tokopedia.digitalb2bclient.entity.CallbackResponse;

public class Callback {
    private DigitalSignature signer;

    public Callback(DigitalSignature signer) {
        this.signer = signer;
    }

    public CallbackResponse execute(CallbackRequest req) throws Exception {
        CallbackResponse resp = new CallbackResponse(req.getRaw());
        if (req.getSignature() == null || req.getSignature() == "") {
            return resp;
        }

        if (!this.signer.Verify(req.getSignature(), req.getRaw())) {
            throw new Exception("Signature verification failed");
        }

        return resp;
    }
}
