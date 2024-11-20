package io.github.ptsat.digitalb2bclient.utils;

import java.net.http.HttpRequest;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class RequestBuilder {
    static String version = "v1.0.0";

    public static HttpRequest.Builder getCommonRequest(String token){
        return HttpRequest.newBuilder()
                .header(Headers.AUTHORIZATION, "Bearer " + token)
                .header(Headers.DATE, ZonedDateTime.now(ZoneId.of("GMT")).
                        format(DateTimeFormatter.RFC_1123_DATE_TIME))
                .header(Headers.SDK_VERSION, version);
    }
}
