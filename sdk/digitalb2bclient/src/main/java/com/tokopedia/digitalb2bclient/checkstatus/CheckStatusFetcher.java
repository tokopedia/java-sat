package com.tokopedia.digitalb2bclient.checkstatus;

import com.tokopedia.digitalb2bclient.entity.CheckStatusPayload;
import com.tokopedia.digitalb2bclient.entity.CheckStatusResponse;

public interface CheckStatusFetcher {
    CheckStatusResponse Fetch(CheckStatusPayload payload) throws Exception;
}
