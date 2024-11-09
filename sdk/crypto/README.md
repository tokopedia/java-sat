### HOW TO USE DIGITAL SIGNATURE

```java
PublicKey publicKey=CryptoKey.getPublicKeyPemFile("src/main/java/com/tokopedia/key/pub.pem");
        PrivateKey privateKey=CryptoKey.getPrivateKeyPemFile("src/main/java/com/tokopedia/key/priv.pem");

        DigitalSignature digitalSignature=new DigitalSignature()
        .setPublicKey(publicKey)
        .setPrivateKey(privateKey)
        .setPaddingType(PADDING_TYPE_PKCS)
        .build();


        String msg="{\"name\" : \"Tokopedia\"}";;

        DigitalSignatureSignResponse signature=digitalSignature.Sign(msg);

        System.out.println("Signature : "+signature.signature);
        System.out.println("Message : "+signature.canonicalizedData);
        System.out.println("verified : "+digitalSignature.Verify(signature.signature,msg));
```

### HOW TO USE ENCRYPTION

```java
PublicKey publicKey = CryptoKey.getPublicKeyPemFile("src/main/java/com/tokopedia/key/pub.pem");
        PrivateKey privateKey = CryptoKey.getPrivateKeyPemFile("src/main/java/com/tokopedia/key/priv.pem");

        Encryption encryption = new Encryption().setPublicKey(publicKey).setPrivateKey(privateKey).build();

        String payload = "{\"hello\": \"world\"}";

        //AES only supports key sizes of 16, 24 or 32 bytes
        String key = "tokopedia:ts-1647510734065138000";

        CryptoResponse encryptionResponse = encryption.encrypt(payload, key);
        System.out.println("Encrypted Key : "+encryptionResponse.getKey());
        System.out.println("Encrypted Payload : "+encryptionResponse.getPayload());

        CryptoResponse decryptionResponse = encryption.decrypt(encryptionResponse.getPayload(), encryptionResponse.getKey());
        System.out.println("Decrypted Key : "+decryptionResponse.getKey());
        System.out.println("Decrypted Payload : "+decryptionResponse.getPayload());
```