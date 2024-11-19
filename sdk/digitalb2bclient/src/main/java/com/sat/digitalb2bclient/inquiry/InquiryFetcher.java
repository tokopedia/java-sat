package com.sat.digitalb2bclient.inquiry;

import com.sat.digitalb2bclient.entity.InquiryPayload;
import com.sat.digitalb2bclient.entity.InquiryResponse;

public interface InquiryFetcher {
    InquiryResponse Fetch(InquiryPayload req) throws Exception;
}
