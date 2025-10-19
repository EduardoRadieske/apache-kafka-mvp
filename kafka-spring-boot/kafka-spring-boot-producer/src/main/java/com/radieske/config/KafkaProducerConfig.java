package com.radieske.config;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.support.serializer.JsonSerializer;

import com.radieske.dto.OrderDTO;

@Configuration
public class KafkaProducerConfig
{
	@Value(value = "${spring.kafka.bootstrap-servers}")
	private String bootstrapServer;
	
	@Bean
	Map<String, Object> producerConfigs() {
	    Map<String, Object> props = new HashMap<>();
	    props.put(JsonSerializer.ADD_TYPE_INFO_HEADERS, false);
	    props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServer);
	    props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
	    props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);
	    // See https://kafka.apache.org/documentation/#producerconfigs for more properties
	    return props;
	}
	
	@Bean
	ProducerFactory<String, OrderDTO> producerFactory() {
	    return new DefaultKafkaProducerFactory<>(producerConfigs());
	}
	
	@Bean
	KafkaTemplate<String, OrderDTO> kafkaTemplate() {
	    return new KafkaTemplate<String, OrderDTO>(producerFactory());
	}
	
}
