package io.github.ptsat.digitalb2bclient.crypto.signature;

import java.security.PrivateKey;
import java.security.PublicKey;

public interface DigitalSignatureCore {

    String Sign(PrivateKey privateKey, String data) throws Exception;

    boolean Verify(PublicKey publicKey, String signature, String msg) throws Exception;
}
