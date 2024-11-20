package io.github.ptsat.digitalb2bclient.inquiry;

import io.github.ptsat.digitalb2bclient.entity.InquiryPayload;
import io.github.ptsat.digitalb2bclient.entity.InquiryResponse;

public interface InquiryFetcher {
    InquiryResponse Fetch(InquiryPayload req) throws Exception;
}
