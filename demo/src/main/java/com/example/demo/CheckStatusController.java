package com.example.demo;

import io.github.ptsat.digitalb2bclient.entity.CheckStatusResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CheckStatusController {

	@GetMapping("/check-status/{request_id}")
	public CheckStatusResponse index(@PathVariable("request_id") String requestId) throws Exception {
		// Pass the requestId to the SATClient
		CheckStatusResponse checkStatusResponse = SATClient.getInstance().doCheckStatus(requestId);
		checkStatusResponse.getData();
		return checkStatusResponse;
	}
}