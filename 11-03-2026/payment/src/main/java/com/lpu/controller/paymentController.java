package com.lpu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.entity.paymententity;
import com.lpu.service.paymentService;

@RequestMapping("/payments")
@RestController
public class paymentController {
	
	@Autowired
	private paymentService service;
	
	@PostMapping("/save")
	public paymententity register(@RequestBody paymententity p) {
		return service.save(p);
	}
	
	@GetMapping("/get/{id}")
	public paymententity getPayment(@PathVariable int id) {
		return service.get(id);
	}
}
