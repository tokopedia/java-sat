package io.github.ptsat.digitalb2bclient.balance;

import io.github.ptsat.digitalb2bclient.entity.CheckBalanceResponse;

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
