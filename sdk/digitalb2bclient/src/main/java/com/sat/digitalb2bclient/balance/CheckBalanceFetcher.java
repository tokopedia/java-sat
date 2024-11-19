package com.sat.digitalb2bclient.balance;

import com.sat.digitalb2bclient.entity.CheckBalanceResponse;

public interface CheckBalanceFetcher {
    CheckBalanceResponse Fetch() throws Exception;
}
