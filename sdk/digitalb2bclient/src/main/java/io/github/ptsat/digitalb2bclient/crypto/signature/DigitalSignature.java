package io.github.ptsat.digitalb2bclient.crypto.signature;

import io.github.ptsat.digitalb2bclient.crypto.signature.impl.DigitalSignatureCorePSS;
import io.github.ptsat.digitalb2bclient.crypto.signature.impl.DigitalSignatureCorePKCS;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Security;

public class DigitalSignature {
    public static final String PADDING_TYPE_PSS = "PSS";
    public static final String PADDING_TYPE_PKCS = "PKCS";
    private String paddingType;
    private PrivateKey privateKey;
    private PublicKey publicKey;
    private DigitalSignatureCore digitalSignatureCore;

    public DigitalSignature() {
        if (Security.getProvider(BouncyCastleProvider.PROVIDER_NAME) == null) {
            Security.addProvider(new BouncyCastleProvider());
        }
    }

    public DigitalSignature(String paddingType, PrivateKey privateKey, PublicKey publicKey) {
        digitalSignatureFactory(paddingType);
        this.publicKey = publicKey;
        this.privateKey = privateKey;
    }

    public DigitalSignature setPaddingType(String paddingType) {
        this.paddingType = paddingType;

        return this;
    }

    public DigitalSignature setPrivateKey(PrivateKey privateKey) {
        this.privateKey = privateKey;

        return this;
    }

    public DigitalSignature setPublicKey(PublicKey publicKey) {
        this.publicKey = publicKey;

        return this;
    }

    public DigitalSignature build() {
        return new DigitalSignature(this.paddingType, this.privateKey, this.publicKey);
    }

    public DigitalSignatureSignResponse Sign(String data) throws Exception {
        try {
            String signature = digitalSignatureCore.Sign(privateKey, data);
            return new DigitalSignatureSignResponse(signature);
        } catch (Exception e) {
            throw e;
        }
    }

    public boolean Verify(String signature, String msg) throws Exception {
        return digitalSignatureCore.Verify(publicKey, signature, msg);
    }

    private void digitalSignatureFactory(String padding_type) {
        digitalSignatureCore = new DigitalSignatureCorePKCS();
        if (padding_type.equals(PADDING_TYPE_PSS)) {
            digitalSignatureCore = new DigitalSignatureCorePSS();
        }
    }
}
