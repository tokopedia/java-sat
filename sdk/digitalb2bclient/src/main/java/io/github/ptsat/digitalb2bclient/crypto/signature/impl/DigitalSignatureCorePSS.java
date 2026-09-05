package io.github.ptsat.digitalb2bclient.crypto.signature.impl;

import io.github.ptsat.digitalb2bclient.crypto.CryptoKey;
import io.github.ptsat.digitalb2bclient.crypto.signature.DigitalSignatureCore;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.util.Base64;

public class DigitalSignatureCorePSS implements DigitalSignatureCore {

    public static final String SHA256_WITH_RSAPSS_ALGORITHM = "SHA256withRSA/PSS";
    public static final String SHA256_ALGORITHM = "SHA256";
    public static final String RSA_WITH_PSS_PADDING = "NONEwithRSASSA-PSS";
    public static final String MGF_MGF1 = "MGF1";

    public DigitalSignatureCorePSS() {
    }

    /**
     * This method is used to sign data with private key
     * 
     * @param privateKey is the private key that we will use to sign,
     * @param data       is the data that we will sign using the private key,
     * @return string This returns the signature.
     */
    public String Sign(PrivateKey privateKey, String data) throws Exception {

        try {
            MessageDigest digestor256 = MessageDigest.getInstance(SHA256_ALGORITHM, BouncyCastleProvider.PROVIDER_NAME);

            byte[] message = data.getBytes();
            byte[] documentDigest256 = digestor256.digest(message);

            Integer saltLength = GetPSSSaltLength(CryptoKey.getPublicKeyFromPrivateKey(privateKey));

            Signature signature = Signature.getInstance(RSA_WITH_PSS_PADDING, BouncyCastleProvider.PROVIDER_NAME);
            MGF1ParameterSpec mgfParam = new MGF1ParameterSpec(SHA256_ALGORITHM);
            PSSParameterSpec pssParam = new PSSParameterSpec(SHA256_ALGORITHM, MGF_MGF1, mgfParam, saltLength, 1);

            signature.setParameter(pssParam);
            signature.initSign(privateKey);
            signature.update(documentDigest256);

            byte[] sigBytes = signature.sign();
            byte[] sig64 = Base64.getEncoder().encode(sigBytes);

            return new String(sig64);
        } catch (Exception e) {
            throw e;
        }
    }

    /**
     * This method is to be used to verify a signature
     * 
     * @param publicKey is the public key that we will use to verify,
     * @param signature is a signature that we will verify,
     * @param msg       is the data that we will verify using the public key,
     * @return boolean is the result of digital signature verification whether it is
     *         valid or not.
     */
    public boolean Verify(PublicKey publicKey, String signature, String msg) throws Exception {

        try {
            Integer saltLength = GetPSSSaltLength(publicKey);

            byte[] sigBytes = Base64.getDecoder().decode(signature.getBytes());
            Signature ver = Signature.getInstance(SHA256_WITH_RSAPSS_ALGORITHM, BouncyCastleProvider.PROVIDER_NAME);

            MGF1ParameterSpec mgfParam = new MGF1ParameterSpec(SHA256_ALGORITHM);
            PSSParameterSpec pssParam = new PSSParameterSpec(SHA256_ALGORITHM, MGF_MGF1, mgfParam, saltLength, 1);

            ver.setParameter(pssParam);
            ver.initVerify(publicKey);
            ver.update(msg.getBytes());

            return ver.verify(sigBytes);

        } catch (Exception e) {
            throw e;
        }
    }

    /**
     * This method is to be used to calculate PSS Salt Length based on public key
     * 
     * @param publicKey is the public key that we will use to get modulus,
     * @return Integer is the result of PSS Salt Length Auto.
     */
    private Integer GetPSSSaltLength(PublicKey publicKey) {
        RSAPublicKey rsaPub = (RSAPublicKey) (publicKey);
        BigInteger publicKeyModulus = rsaPub.getModulus();
        Integer saltLength = (publicKeyModulus.bitLength() - 1 + 7) / 8 - 2 - 32;

        return saltLength;
    }
}
