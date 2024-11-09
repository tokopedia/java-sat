package com.tokopedia.digitalb2bclient.checkout;

import com.tokopedia.digitalb2bclient.entity.CheckOutPayload;
import com.tokopedia.digitalb2bclient.entity.CheckOutResponse;

public interface CheckOutFetcher {
    CheckOutResponse Fetch(CheckOutPayload req) throws Exception;
}
