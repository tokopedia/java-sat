package com.tokopedia.digitalb2bclient.balance;

import com.tokopedia.digitalb2bclient.entity.CheckBalancePayload;
import com.tokopedia.digitalb2bclient.entity.CheckBalanceResponse;

public interface CheckBalanceFetcher {
    CheckBalanceResponse Fetch(CheckBalancePayload payload) throws Exception;
}
