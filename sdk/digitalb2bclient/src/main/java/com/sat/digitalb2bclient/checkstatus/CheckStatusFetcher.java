package com.sat.digitalb2bclient.checkstatus;

import com.sat.digitalb2bclient.entity.CheckStatusPayload;
import com.sat.digitalb2bclient.entity.CheckStatusResponse;

public interface CheckStatusFetcher {
    CheckStatusResponse Fetch(CheckStatusPayload payload) throws Exception;
}
