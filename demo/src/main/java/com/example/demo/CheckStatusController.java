package com.example.demo;

import com.tokopedia.digitalb2bclient.entity.CheckStatusResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CheckStatusController {

	@GetMapping("/check-status")
	public CheckStatusResponse index() throws Exception {
		CheckStatusResponse checkStatusResponse = SATClient.getInstance().doCheckStatus("requestID");
		checkStatusResponse.getData();
		return checkStatusResponse;
	}
}