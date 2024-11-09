package com.example.demo;

import com.tokopedia.digitalb2bclient.entity.CheckOutRequest;
import com.tokopedia.digitalb2bclient.entity.CheckOutResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CheckOutController {

	@GetMapping("/checkout")
	public CheckOutResponse index() throws Exception {


		CheckOutRequest req = new CheckOutRequest(
				"test001",
				"15k-xl",
				"089911311111",
				0,
				null,
				"downline-key");

		CheckOutResponse checkOutResponse = SATClient.getInstance().doCheckOut(req);
		checkOutResponse.getData();
		return checkOutResponse;
	}
}