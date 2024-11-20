package com.example.demo;

import io.github.ptsat.digitalb2bclient.entity.InquiryRequest;
import io.github.ptsat.digitalb2bclient.entity.InquiryResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InquiryController {

	@GetMapping("/inquiry")
	public InquiryResponse index() throws Exception {

		InquiryRequest req = new InquiryRequest(
				"telkom-indihome",
				"02182221111",
				null,
				"downline-key");

		InquiryResponse inquiryResponse = SATClient.getInstance().doInquiry(req);
		return inquiryResponse;
	}
}