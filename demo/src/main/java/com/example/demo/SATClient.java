package com.example.demo;

import io.github.ptsat.digitalb2bclient.DigitalB2BClientImpl;
import io.github.ptsat.digitalb2bclient.config.Config;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class SATClient {

    private static final DigitalB2BClientImpl INSTANCE;

    static {
        try {

            Map<String, String> envFile = loadEnvFile(".env");

            Config config = Config.builder()
                    .setClientID(envFile.get("SAT_TEST_CLIENT_ID"))
                    .setClientSecret(envFile.get("SAT_TEST_CLIENT_SECRET"))
                    .setPrivateKey(envFile.get("SAT_TEST_PRIVATE_KEY"))
                    .setSATPublicKey(envFile.get("SAT_TEST_PUBLIC_KEY"))
                    .setIsProduction(false)
                    .build();
            INSTANCE = new DigitalB2BClientImpl(config);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static DigitalB2BClientImpl getInstance(){
        return INSTANCE;
    }
    public static Map<String, String> loadEnvFile(String filePath) throws IOException {
        Map<String, String> envMap = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                // Ignore empty lines and comments
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }
                // Split key-value pairs
                String[] parts = line.split("=", 2);
                if (parts.length == 2) {
                    String key = parts[0].trim();
                    String value = parts[1].trim().replace("\\n","\n");;

                    envMap.put(key, value);
                    envMap.put(key, value);
                }
            }
        }

        return envMap;
    }
}
