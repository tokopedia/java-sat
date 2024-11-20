package io.github.ptsat.digitalb2bclient.inquiry;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.ptsat.digitalb2bclient.entity.Request;
import io.github.ptsat.digitalb2bclient.entity.InquiryPayload;
import io.github.ptsat.digitalb2bclient.entity.InquiryRequest;
import io.github.ptsat.digitalb2bclient.entity.InquiryResponse;

public class Inquiry {
    private InquiryFetcher fetcher;

    public Inquiry( InquiryFetcher fetcher) throws Exception {
        this.fetcher = fetcher;
    }

    public InquiryPayload getPayload(InquiryRequest req) throws Exception {
        Request request = req.generateRequest();
        ObjectMapper objectMapper = new ObjectMapper();
        String jsonPayload = objectMapper.writeValueAsString(request);
        return new InquiryPayload(jsonPayload);
    }

    public InquiryResponse execute(InquiryPayload payload) throws Exception {
        return this.fetcher.Fetch(payload);
    }
}