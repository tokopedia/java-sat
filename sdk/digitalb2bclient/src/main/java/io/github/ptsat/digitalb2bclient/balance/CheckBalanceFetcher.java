package io.github.ptsat.digitalb2bclient.balance;

import io.github.ptsat.digitalb2bclient.entity.CheckBalanceResponse;

public interface CheckBalanceFetcher {
    CheckBalanceResponse Fetch() throws Exception;
}
