package io.github.ptsat.digitalb2bclient.checkout;

import io.github.ptsat.digitalb2bclient.entity.CheckOutPayload;
import io.github.ptsat.digitalb2bclient.entity.CheckOutResponse;

public interface CheckOutFetcher {
    CheckOutResponse Fetch(CheckOutPayload req) throws Exception;
}
