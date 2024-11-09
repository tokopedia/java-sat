package com.tokopedia.digitalb2bclient.balance;

import com.tokopedia.digitalb2bclient.entity.*;

import java.util.Map;

public class CheckBalance {
    private String version;
    private CheckBalanceFetcher fetcher;

    public CheckBalance(
            String version,
            CheckBalanceFetcher fetcher) throws Exception {
        this.version = version;
        this.fetcher = fetcher;
    }

    public CheckBalancePayload getPayload(CheckBalanceRequest req) {
        return new CheckBalancePayload(
                generateHeaders(req));
    }

    private Map<String, String> generateHeaders(CheckBalanceRequest req) {
        return Header.generateCommonHeaders(
                req.getToken(),
                version);
    }

    public CheckBalanceResponse execute(CheckBalancePayload payload) throws Exception {
        return this.fetcher.Fetch(payload);
    }
}
