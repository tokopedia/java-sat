package io.github.ptsat.digitalb2bclient.crypto;

import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.util.io.pem.PemObject;
import org.bouncycastle.util.io.pem.PemReader;

import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Security;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.RSAPublicKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.stream.Stream;

public class CryptoKey {

    public static final String RSA_ALGORITHM = "RSA";

    /**
     * This method is to be used to get public key from pem file
     * 
     * @param filePath is the name of the pem file that contains the public key,
     * @return PublicKey is the result PublicKey object.
     */
    public static PublicKey getPublicKeyPemFile(String filePath) throws Exception {
        String fileContent = CryptoKey.getFileContent(filePath);
        return getPublicKey(fileContent);
    }

    /**
     * This method is to be used to get private key from pem file
     * 
     * @param filePath is the name of the pem file that contains the private key,
     * @return PrivateKey is the result PrivateKey object.
     */
    public static PrivateKey getPrivateKeyPemFile(String filePath) throws Exception {
        String fileContent = CryptoKey.getFileContent(filePath);
        return getPrivateKey(fileContent);
    }

    /**
     * This method is to be used to get public key from string
     * 
     * @param publicKey is a string containing the public key,
     * @return PublicKey is the result PublicKey object.
     */
    public static PublicKey getPublicKey(String publicKey) throws Exception {
        if (Security.getProvider(BouncyCastleProvider.PROVIDER_NAME) == null) {
            Security.addProvider(new BouncyCastleProvider());
        }

        StringReader stringReader = new StringReader(publicKey);
        PemReader pemReader = new PemReader(stringReader);

        try {
            PemObject pemObject = pemReader.readPemObject();
            KeyFactory factory = KeyFactory.getInstance(RSA_ALGORITHM);
            X509EncodedKeySpec pubKeySpec = new X509EncodedKeySpec(pemObject.getContent());

            return factory.generatePublic(pubKeySpec);
        } catch (Exception e) {
            throw e;
        }
    }

    /**
     * This method is to be used to get private key from string
     * 
     * @param privateKey is a string containing the private key,
     * @return PrivateKey is the result PrivateKey object.
     */
    public static PrivateKey getPrivateKey(String privateKey) throws Exception {
        if (Security.getProvider(BouncyCastleProvider.PROVIDER_NAME) == null) {
            Security.addProvider(new BouncyCastleProvider());
        }

        StringReader stringReader = new StringReader(privateKey);
        PemReader pemReader = new PemReader(stringReader);

        try {
            PemObject pemObject = pemReader.readPemObject();
            if (pemObject == null) {
                throw new IllegalArgumentException("Invalid PEM format or empty input");
            }
            KeyFactory factory = KeyFactory.getInstance(RSA_ALGORITHM);
            PKCS8EncodedKeySpec privateKeySpec = new PKCS8EncodedKeySpec(pemObject.getContent());
            factory.generatePrivate(privateKeySpec);

            return factory.generatePrivate(privateKeySpec);
        } catch (Exception e) {
            throw e;
        }
    }

    /**
     * This method is to be used to get public key from private key
     * 
     * @param privateKey is a string containing the private key,
     * @return PublicKey is the result PublicKey object.
     */
    public static PublicKey getPublicKeyFromPrivateKey(PrivateKey privateKey) throws Exception {
        try {
            RSAPrivateCrtKey privkey = (RSAPrivateCrtKey) privateKey;
            RSAPublicKeySpec publicKeySpec = new RSAPublicKeySpec(privkey.getModulus(),
                    privkey.getPublicExponent());
            KeyFactory keyFactory = KeyFactory.getInstance(RSA_ALGORITHM);
            PublicKey publicKey = keyFactory.generatePublic(publicKeySpec);

            return publicKey;
        } catch (Exception e) {
            throw e;
        }
    }

    /**
     * This method is to be used to get content from file
     * 
     * @param fileName is the name of the file that we will get its content,
     * @return String is the contents of the file.
     */
    public static String getFileContent(String fileName) throws Exception {
        Path filePath = Paths.get(fileName);
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(String.valueOf(filePath)), StandardCharsets.UTF_8)) {
            // Read the content with Stream
            stream.forEach(s -> contentBuilder.append(s).append("\n"));
        } catch (IOException e) {
            throw e;
        }

        return contentBuilder.toString();
    }
}
