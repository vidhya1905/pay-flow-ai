package com.payflow.payment_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
	@RequestMapping("/api/v1/payments")
	public class PaymentController {

	    @GetMapping("/welcome1")
	    public String welcome() {
	        return "Welcome to PayFlow AI Payment Service!";
	    }
	}
