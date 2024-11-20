package io.github.ptsat.digitalb2bclient.entity;

import java.util.HashMap;
import java.util.Map;

public class Header {

    public static final String SIGNATURE = "Signature";
    public static final String SDK_VERSION = "SDK-Version";
    public static final String AUTHORIZATION = "Authorization";
    public static final String CONTENT_TYPE = "Content-Type";

    public static Map<String, String> generateCommonHeaders(
            String token,
            String version) {
        Map<String, String> headers = new HashMap<String, String>();
        headers.put(CONTENT_TYPE, "application/json");
        headers.put(AUTHORIZATION, "Bearer " + token);
        headers.put(SDK_VERSION, version);
        return headers;
    }

}
