package io.github.ptsat.digitalb2bclient.crypto.signature.impl;

import io.github.ptsat.digitalb2bclient.crypto.signature.DigitalSignatureCore;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

import javax.crypto.Cipher;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.util.Base64;

public class DigitalSignatureCorePKCS implements DigitalSignatureCore {

    public static final String SHA256_WITH_RSA_ALGORITHM = "SHA256withRSA";
    public static final String SHA256_ALGORITHM = "SHA-256";
    public static final String RSA_WITH_PKCS_PADDING = "RSA/None/PKCS1Padding";

    public DigitalSignatureCorePKCS() {

    }

    /**
     * This method is used to sign data with private key
     * 
     * @param privateKey is the private key that we will use to sign,
     * @param data       is the data that we will sign using the private key,
     * @return string This return of the signature.
     */
    public String Sign(PrivateKey privateKey, String data) throws Exception {
        try {
            Signature signature = Signature.getInstance(SHA256_WITH_RSA_ALGORITHM, BouncyCastleProvider.PROVIDER_NAME);
            signature.initSign(privateKey);

            byte[] message = data.getBytes();
            signature.update(message);

            byte[] sigBytes = signature.sign();

            byte[] sig64 = Base64.getEncoder().encode(sigBytes);
            return new String(sig64);
        } catch (Exception e) {
            throw e;
        }
    }

    /**
     * This method to be used to verify of a signature
     * 
     * @param publicKey is the public key that we will use to verify,
     * @param signature is a signature that we will verify,
     * @param msg       is the data that we will verify using the public key,
     * @return boolean is the result of digital signature verification whether it is
     *         valid or not.
     */
    public boolean Verify(PublicKey publicKey, String signature, String msg) throws Exception {
        try {
            byte[] sigBytes = Base64.getDecoder().decode(signature.getBytes());

            Cipher cipher = Cipher.getInstance(RSA_WITH_PKCS_PADDING, BouncyCastleProvider.PROVIDER_NAME);
            cipher.init(Cipher.DECRYPT_MODE, publicKey);

            byte[] decSig = cipher.doFinal(sigBytes);
            ASN1InputStream aIn = new ASN1InputStream(decSig);
            ASN1Sequence seq = (ASN1Sequence) aIn.readObject();

            MessageDigest hash = MessageDigest.getInstance(SHA256_ALGORITHM, BouncyCastleProvider.PROVIDER_NAME);
            hash.update(msg.getBytes());

            ASN1OctetString sigHash = (ASN1OctetString) seq.getObjectAt(1);
            aIn.close();
            return MessageDigest.isEqual(hash.digest(), sigHash.getOctets());
        } catch (Exception e) {
            throw e;
        }
    }
}
