package com.lpu.recharge_service.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.recharge_service.Services.RechargeService;
import com.lpu.recharge_service.dto.RequestMessageDto;

@RequestMapping("/recharge")
@RestController
public class rechargeController {
	
	
	private RechargeService service;

	public rechargeController(RechargeService service) {
 		this.service = service;
	}
	
	@PostMapping("/sendMessage")
	public String sendRequest(@RequestBody  RequestMessageDto message) {
		return service.sendRequest(message);
	}
	
	// client(message) ->controller(message)->service(message) ->rabbitMq(message) -> consumer(message)
	
	

}
