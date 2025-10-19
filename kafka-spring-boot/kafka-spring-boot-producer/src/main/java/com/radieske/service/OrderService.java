package com.radieske.service;

import java.util.UUID;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.radieske.dto.OrderDTO;

@Service
public class OrderService
{
	@Autowired
	private KafkaTemplate<String, OrderDTO> kafkaTemplate;
	
	private final Logger logger = Logger.getLogger("ORDER");
	
	public void sendOrder(OrderDTO order) 
	{
		String key = UUID.randomUUID().toString();
		
		logger.info("Send order to Kafka: " + key);
		
		kafkaTemplate.send("orders", key, order);
	}
}
