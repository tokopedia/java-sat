package io.github.ptsat.digitalb2bclient.checkstatus;

import io.github.ptsat.digitalb2bclient.entity.CheckStatusPayload;
import io.github.ptsat.digitalb2bclient.entity.CheckStatusResponse;

public interface CheckStatusFetcher {
    CheckStatusResponse Fetch(CheckStatusPayload payload) throws Exception;
}
