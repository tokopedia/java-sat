package com.example.demo;

import com.tokopedia.digitalb2bclient.DigitalB2BClientImpl;
import com.tokopedia.digitalb2bclient.config.Config;
import com.tokopedia.digitalb2bclient.entity.CheckBalanceResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@RestController
public class CheckBalanceController {
        @GetMapping("/get-balance")

        public Map<String,String> index() throws Exception {

                DigitalB2BClientImpl client = SATClient.getInstance();

                CheckBalanceResponse balance = client.getBalance();
                Map<String,String> resp = new HashMap<>();
                long currentBalance= balance.getData().getAttributes().getsaldo();
                if (balance.isError()){
                    resp.put("error", Arrays.toString(balance.getErrors()));
                }else {
                    resp.put("balance",String.valueOf(currentBalance));
                }
                return resp;
        }
}
