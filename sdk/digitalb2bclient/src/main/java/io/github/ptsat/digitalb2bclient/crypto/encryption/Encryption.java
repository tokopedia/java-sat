package io.github.ptsat.digitalb2bclient.crypto.encryption;

import org.bouncycastle.jce.provider.BouncyCastleProvider;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import javax.crypto.spec.SecretKeySpec;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Security;
import java.security.spec.MGF1ParameterSpec;
import java.util.Arrays;
import java.util.Base64;

public class Encryption {

    public static final String RSA_WITH_SHA256_MGF1 = "RSA/ECB/OAEPWithSHA-256AndMGF1Padding";
    public static final String SHA256_ALGORITHM = "SHA-256";
    public static final String MGF_MGF1 = "MGF1";
    public static final String AES_ALGORITHM = "AES";
    public static final String AES_TRANSFORMATION = "AES/GCM/NoPadding";


    private PrivateKey privateKey;

    private PublicKey publicKey;

    public Encryption() {
        if (Security.getProvider(BouncyCastleProvider.PROVIDER_NAME) == null) {
            Security.addProvider(new BouncyCastleProvider());
        }
    }

    public Encryption(PrivateKey privateKey, PublicKey publicKey) {
        this.privateKey = privateKey;
        this.publicKey = publicKey;
    }

    public Encryption setPrivateKey(PrivateKey privateKey) {
        this.privateKey = privateKey;
        return this;
    }

    public Encryption setPublicKey(PublicKey publicKey) {
        this.publicKey = publicKey;
        return this;
    }

    public Encryption build() {
        return new Encryption(this.privateKey, this.publicKey);
    }

    /**
     * This method is to be used to encrypt key
     * @param key is the key which will be encrypted,
     * @return String is the result of encrypted key.
     */
    public String encryptKey(String key) {

        try {
            Cipher cipher = Cipher.getInstance(RSA_WITH_SHA256_MGF1);
            OAEPParameterSpec oaepParameterSpec = new OAEPParameterSpec(SHA256_ALGORITHM, MGF_MGF1, new MGF1ParameterSpec(SHA256_ALGORITHM), PSource.PSpecified.DEFAULT);
            cipher.init(Cipher.ENCRYPT_MODE, this.publicKey, oaepParameterSpec);
            byte[] encryptedKey = cipher.doFinal(key.getBytes());

            return Base64.getEncoder().encodeToString(encryptedKey);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return "";

    }

    /**
     * This method is to be used to decrypt Key
     * @param key is the key which will be decrypted,
     * @return String is the result of decrypted key.
     */
    public String decryptKey(String key) {

        try {
            Cipher cipher = Cipher.getInstance(RSA_WITH_SHA256_MGF1);
            OAEPParameterSpec oaepParameterSpec = new OAEPParameterSpec(SHA256_ALGORITHM, MGF_MGF1, new MGF1ParameterSpec(SHA256_ALGORITHM), PSource.PSpecified.DEFAULT);
            cipher.init(Cipher.DECRYPT_MODE, this.privateKey,oaepParameterSpec);

            byte[] keyDecoded = Base64.getDecoder().decode(key.getBytes());
            byte[] result = cipher.doFinal(keyDecoded);
            return new String(result);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return "";

    }

    /**
     * This method is to be used to encrypt payload
     * @param payload is the payload which will be encrypted,
     * @param key which will be used to encrypt the payload,
     * @return String is the result of encrypted payload.
     */
    public String encryptPayload(String payload, String key) {

        try {
            payload = payload.replaceAll("\\s", "");

            byte[] nonce = new byte[12];
            new SecureRandom().nextBytes(nonce);

            SecretKey secretKey = new SecretKeySpec(key.getBytes(), AES_ALGORITHM);
            GCMParameterSpec params = new GCMParameterSpec(128, nonce);

            Cipher cipher = Cipher.getInstance(AES_TRANSFORMATION);
            cipher.init(Cipher.ENCRYPT_MODE, secretKey, params);
            byte[] encryptedText = cipher.doFinal(payload.getBytes(StandardCharsets.UTF_8));
            ByteBuffer byteBuffer = ByteBuffer.allocate(nonce.length + encryptedText.length);
            byteBuffer.put(encryptedText);
            byteBuffer.put(nonce);

            return Base64.getEncoder().encodeToString(byteBuffer.array());
        } catch (Exception e) {
            e.printStackTrace();
        }

        return "";
    }

    /**
     * This method is to be used to decrypt payload
     * @param payload is the payload which will be decrypted,
     * @param key which will be used to decrypt the payload,
     * @return String is the result of decrypted payload.
     */
    public String decryptPayload(String payload, String key) {

        try {
            byte[] payloadByte = Base64.getDecoder().decode(payload);

            byte[] nonce = Arrays.copyOfRange(payloadByte, payloadByte.length-12, payloadByte.length);
            byte[] decode = Arrays.copyOfRange(payloadByte, 0, payloadByte.length-12);

            SecretKey secretKey = new SecretKeySpec(key.getBytes(), AES_ALGORITHM);
            GCMParameterSpec params = new GCMParameterSpec(128, nonce);

            Cipher cipher = Cipher.getInstance(AES_TRANSFORMATION);
            cipher.init(Cipher.DECRYPT_MODE, secretKey, params);

            byte[] plaintext = cipher.doFinal(decode);

            return new String(plaintext);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return "";
    }

    /**
     * This method is to be used to encrypt payload and key
     * @param payload is the payload which will be encrypted,
     * @param key is the key which will be encrypted,
     * @return CryptoResponse is the result of encrypted payload and key.
     */
    public CryptoResponse encrypt(String payload, String key) {
        CryptoResponse encryptionResponse = new CryptoResponse();
        encryptionResponse.setKey(encryptKey(key));
        encryptionResponse.setPayload(encryptPayload(payload, key));

        return encryptionResponse;
    }

    /**
     * This method is to be used to decrypt payload and key
     * @param payload is the payload which will be decrypted,
     * @param key is the key which will be decrypted,
     * @return CryptoResponse is the result of decrypted payload and key.
     */
    public CryptoResponse decrypt(String payload, String key) {
        String decryptKey = decryptKey(key);

        CryptoResponse encryptionResponse = new CryptoResponse();
        encryptionResponse.setKey(decryptKey);
        encryptionResponse.setPayload(decryptPayload(payload, decryptKey));

        return encryptionResponse;
    }
}
