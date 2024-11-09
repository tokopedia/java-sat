package com.tokopedia.digitalb2bclient.inquiry;

import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tokopedia.digitalb2bclient.entity.Header;
import com.tokopedia.digitalb2bclient.entity.InquiryPayload;
import com.tokopedia.digitalb2bclient.entity.InquiryRequest;
import com.tokopedia.digitalb2bclient.entity.InquiryResponse;
import com.tokopedia.digitalb2bclient.entity.Request;

public class Inquiry {
    private String version;
    private InquiryFetcher fetcher;

    public Inquiry(
            String version,
            InquiryFetcher fetcher) throws Exception {
        this.version = version;
        this.fetcher = fetcher;
    }

    public InquiryPayload getPayload(InquiryRequest req) throws Exception {
        Request request = req.generateRequest();
        ObjectMapper objectMapper = new ObjectMapper();
        String jsonPayload = objectMapper.writeValueAsString(request);
        Map<String, String> headers = generateHeaders(req);
        return new InquiryPayload(jsonPayload, headers);
    }

    private Map<String, String> generateHeaders(InquiryRequest req) {
        Map<String, String> headers = Header.generateCommonHeaders(
                req.getToken(),
                version);
        return headers;
    }

    public InquiryResponse execute(InquiryPayload payload) throws Exception {
        return this.fetcher.Fetch(payload);
    }
}