package com.lpu.recharge_service.Services;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import com.lpu.recharge_service.config.RabbitConfig;
import com.lpu.recharge_service.dto.RequestMessageDto;

@Service
public class RechargeService {
	
	private final RabbitTemplate rabbitTemplate;

	public RechargeService(RabbitTemplate rabbitTemplate) {
 		this.rabbitTemplate = rabbitTemplate;
	}
	
	public String sendRequest(RequestMessageDto message) {
		rabbitTemplate.convertAndSend(RabbitConfig.Queue_name,message);
		
		return "request Sent to Queue";
		
	}
	
	

}
