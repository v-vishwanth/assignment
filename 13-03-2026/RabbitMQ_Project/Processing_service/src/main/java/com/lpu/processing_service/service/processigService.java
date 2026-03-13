package com.lpu.processing_service.service;

import java.util.HashSet;
import java.util.Set;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.lpu.processing_service.config.RabbitConfig;
import com.lpu.processing_service.dto.RequestMessageDto;

@Service
public class processigService {
	
	Set<String> set = new HashSet<String>();
	@RabbitListener(queues=RabbitConfig.Queue_name)
	public void reciveMessage(RequestMessageDto message) {
//		System.out.println("Recharge message recieved for "+ message.getMobileNumber());
		if(!set.contains(message.getMobileNumber())) {
			set.add(message.getMobileNumber());
			System.out.println(message.getMobileNumber()+" has a recharge of "+message.getAmount());
		}
		
		
	}

}
