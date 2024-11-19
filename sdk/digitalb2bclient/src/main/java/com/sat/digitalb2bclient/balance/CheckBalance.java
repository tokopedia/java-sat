package com.sat.digitalb2bclient.balance;

import com.sat.digitalb2bclient.entity.CheckBalanceResponse;

public class CheckBalance {
    private CheckBalanceFetcher fetcher;

    public CheckBalance(
            CheckBalanceFetcher fetcher) throws Exception {
        this.fetcher = fetcher;
    }

    public CheckBalanceResponse execute() throws Exception {
        return this.fetcher.Fetch();
    }
}
