package com.example.demo;

import io.github.ptsat.digitalb2bclient.entity.CheckOutRequest;
import io.github.ptsat.digitalb2bclient.entity.CheckOutResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
public class CheckOutController {

	@GetMapping("/checkout")
	public CheckOutResponse index() throws Exception {

		CheckOutRequest req = new CheckOutRequest(
				"xxxx"+generateRandomString(20)+ System.currentTimeMillis(),
				"pln-postpaid",
				"2121212",
				12500,
				null,
				"downline-key");

		CheckOutResponse checkOutResponse = SATClient.getInstance().doCheckOut(req);
		checkOutResponse.getData();
		if (checkOutResponse.getErrors().length > 0){
			String errorCode = checkOutResponse.getErrors()[0].getCode();
			String errorDetail = checkOutResponse.getErrors()[0].getDetail();
			String errorStatus = checkOutResponse.getErrors()[0].getStatus();
		}
		return checkOutResponse;
	}

	public static String generateRandomString(int length) {
		String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
		Random random = new Random();
		StringBuilder result = new StringBuilder();

		for (int i = 0; i < length; i++) {
			int index = random.nextInt(characters.length());
			result.append(characters.charAt(index));
		}

		return result.toString();
	}
}