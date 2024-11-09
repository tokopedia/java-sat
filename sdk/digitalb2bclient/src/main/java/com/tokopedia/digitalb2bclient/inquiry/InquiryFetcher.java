package com.tokopedia.digitalb2bclient.inquiry;

import com.tokopedia.digitalb2bclient.entity.InquiryPayload;
import com.tokopedia.digitalb2bclient.entity.InquiryResponse;

public interface InquiryFetcher {
    InquiryResponse Fetch(InquiryPayload req) throws Exception;
}
