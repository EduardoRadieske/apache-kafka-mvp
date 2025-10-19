package com.radieske.service;

import java.util.logging.Logger;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

import com.radieske.dto.OrderDTO;

@Service
public class OrderService
{
	private final Logger logger = Logger.getLogger("ORDER CONSUMER 2");
	
	@KafkaListener(id = "consumer2", topicPartitions = { 
			@TopicPartition(topic = "orders", partitions = { "1" } ) 
	})
	public void consumerService(@Payload OrderDTO order,
			@Header(name = KafkaHeaders.RECEIVED_KEY, required = false) String key) 
	{
		logger.info("Order Kafka Key: " + key);
		logger.info("Order Kafka: " + order.toString());
	}
}
