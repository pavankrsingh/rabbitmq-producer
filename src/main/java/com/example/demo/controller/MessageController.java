package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.producer.MessageProducer;
import com.example.demo.record.Employee;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class MessageController {

	private final MessageProducer producer;

	@GetMapping("/publish")
	public String publish(@RequestParam String message) {
		System.out.println("Controller called at " + System.currentTimeMillis());
		producer.send(message);
		return "Message Published";
	}
	
	@PostMapping("/publish")
	public String publishEmployee(@RequestBody Employee employee) {
		
		System.out.println("Controller called at " + System.currentTimeMillis());
		producer.sendEmployeeDetails(employee);
		return "Message Published";
		
		
	}

}
