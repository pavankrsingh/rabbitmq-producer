package com.example.demo.configuration;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

	@Value("${rabbitmq.queue.name}")
	private String queueName;

	@Value("${rabbitmq.exchange.name}")
	private String exchangeName;

	@Value("${rabbitmq.routing.key}")
	private String routingKey;
	
	@Value("${rabbitmq.employee.queue.name}")
	private String employeeQueueName;

	@Value("${rabbitmq.employee.exchange.name}")
	private String employeeExchangeName;

	@Value("${rabbitmq.employee.routing.key}")
	private String employeeRoutingKey;
	
	@Value("${rabbitmq.employee.dlq.name}")
	private String employeeDlqueueName;

	@Value("${rabbitmq.employee.dlq.routing.key}")
	private String employeeDlqueueRoutingKey;

	@Bean
	Queue queue() {
		System.out.println("Queue name : " + queueName);
		return new Queue(queueName);
	}

	@Bean
	TopicExchange exchange() {
		System.out.println("Exchange name : " + exchangeName);
		return new TopicExchange(exchangeName);
	}

	@Bean 
	Binding binding() {
		System.out.println("Routing Key : " + routingKey);
		return BindingBuilder
				.bind(queue())
				.to(exchange())
				.with(routingKey);
	}
	
	

	@Bean
	Queue employeeQueue() {
		return QueueBuilder.durable(employeeQueueName)
				.deadLetterExchange("")
				.deadLetterRoutingKey(employeeDlqueueName)
				.build();
	}

	@Bean
	Queue deadLetterQueue() {
		return new Queue(employeeDlqueueName);
	}
	
	@Bean
	TopicExchange employeeExchange() {
	    return new TopicExchange(employeeExchangeName);
	}

	@Bean
	Binding employeeBinding() {
	    return BindingBuilder
	            .bind(employeeQueue())
	            .to(employeeExchange())
	            .with(employeeRoutingKey);
	}

}
