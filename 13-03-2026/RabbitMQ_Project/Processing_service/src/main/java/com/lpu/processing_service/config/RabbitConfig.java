package com.lpu.processing_service.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
	
	public static  final String Queue_name="Recharge_queue";
	@Bean
	public Queue queue() {
		return new Queue(Queue_name,true);
	}
	@Bean
	public MessageConverter JsonmessageConverter() {
		 return new Jackson2JsonMessageConverter();		
	}

}
