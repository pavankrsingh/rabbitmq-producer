package com.example.demo.producer;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.demo.record.Employee;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MessageProducer {

	private final RabbitTemplate rabbitTemplate;

	@Value("${rabbitmq.exchange.name}")
	private String exchange;

	@Value("${rabbitmq.routing.key}")
	private String routingKey;
	
	@Value("${rabbitmq.employee.exchange.name}")
	private String employeeExchangeName;

	@Value("${rabbitmq.employee.routing.key}")
	private String employeeRoutingKey;

	public void send(String message) {

		rabbitTemplate.convertAndSend(
				exchange,
				routingKey,
				message);

		System.out.println("Sent Message = " + message);
	}

	public void sendEmployeeDetails(Employee employee) {
		rabbitTemplate.convertAndSend(
				employeeExchangeName,
				employeeRoutingKey,
				employee);

		System.out.println("Sent Message = " + employee);
		
	}

}
