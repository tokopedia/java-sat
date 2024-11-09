package com.example.demo;

import com.tokopedia.digitalb2bclient.DigitalB2BClientImpl;
import com.tokopedia.digitalb2bclient.config.Config;

public class SATClient {

    private static final DigitalB2BClientImpl INSTANCE;

    static {
        try {
            Config config = Config.builder()
                    .setClientID("client_id")
                    .setClientSecret("client_secret")
                    .setPrivateKey("")
                    .setPublicKey("")
                    .build();
            INSTANCE = new DigitalB2BClientImpl(config);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static DigitalB2BClientImpl getInstance(){
        return INSTANCE;
    }
}
