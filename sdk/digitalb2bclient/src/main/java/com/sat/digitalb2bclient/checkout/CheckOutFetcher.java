package com.sat.digitalb2bclient.checkout;

import com.sat.digitalb2bclient.entity.CheckOutPayload;
import com.sat.digitalb2bclient.entity.CheckOutResponse;

public interface CheckOutFetcher {
    CheckOutResponse Fetch(CheckOutPayload req) throws Exception;
}
