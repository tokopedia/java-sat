package com.example.demo;

import io.github.ptsat.digitalb2bclient.entity.CallbackRequest;
import io.github.ptsat.digitalb2bclient.entity.CallbackResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CallbackController {

	@GetMapping("/callback")
	public CallbackResponse index() throws Exception {


		CallbackRequest req = new CallbackRequest(
				"S/WR8OzQbfXluxHwbArPsE23alHRDKAD78aUH1uLP+hIz716QQ0l4y5iya3W/A9/V3IM2GXf5SZlr6vOijGQJgr2jjLeU6B94ZnZVPIKbeehmvR/oog4rnNrFHpgRxA9B/gMeZz6jaJLXNGPR3CsUOg3pxu+fbcTfeuAwBL+8obMhj/xphIZ1j8O79eCxrndkWTRkIeZnUHiSb/MXo118f+U4kjCmOV1azZ0osU+C+HKNACGc6O4jBnGKyTjCKQ4xd2SuEM5A3nfBg+aV7A2prYm14FUJBPsEoeLXWgi4eacWXkXNDZRa+GFjYkB1OZLQNUWL+zLsCecQQXmo4bDZg==",
				"{\"data\":{\"type\":\"order\",\"id\":\"test001\",\"attributes\":{\"admin_fee\":0,\"client_name\":\"\",\"client_number\":\"089911311111\",\"error_code\":\"\",\"error_detail\":\"\",\"fields\":null,\"fulfilled_at\":\"2022-07-08T07:37:43Z\",\"fulfillment_result\":[{\"name\":\"Nomor\",\"value\":\"089911311111\"},{\"name\":\"Serial Number\",\"value\":\"TKXL0305956073\"},{\"name\":\"Harga\",\"value\":\"Rp 14.930\"}],\"partner_fee\":0,\"product_code\":\"15k-xl\",\"sales_price\":14930,\"serial_number\":\"TKXL0305956073\",\"status\":\"Success\",\"voucher_code\":\"\"}}}\n");

		CallbackResponse callbackResponse = SATClient.getInstance().getCallback(req);

		return callbackResponse;
	}
}