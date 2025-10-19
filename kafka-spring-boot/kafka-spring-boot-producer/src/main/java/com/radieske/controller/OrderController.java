package com.radieske.controller;

import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.util.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.radieske.dto.OrderDTO;
import com.radieske.service.OrderService;

@RestController
@RequestMapping("/order")
public class OrderController
{
	@Autowired
	private OrderService orderService;
	
	@PostMapping
	public ResponseEntity<Map<String, String>> create(@RequestBody OrderDTO order)
	{
		if (Strings.isEmpty(order.orderId()))
		{
			throw new RuntimeException("Order inválida!");
		}
		
		orderService.sendOrder(order);
		
		Map<String, String> response = new HashMap<>();
		response.put("message", "Order send sucefull!");
		
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
}
