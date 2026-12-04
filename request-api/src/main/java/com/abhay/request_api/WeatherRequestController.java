package com.abhay.request_api;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WeatherRequestController {

	private static final String TOPIC = "topic.abhay.weather";

	private final JmsTemplate jmsTemplate;

	public WeatherRequestController(JmsTemplate jmsTemplate) {
		this.jmsTemplate = jmsTemplate;
	}

	@PostMapping("/weather-requests")
	public ResponseEntity<Void> submit(@RequestBody Map<String, String> body) {
		String city = body.get("city");
		if (city == null || city.isBlank()) {
			return ResponseEntity.badRequest().build();
		}
		jmsTemplate.convertAndSend(TOPIC, city.trim());
		return ResponseEntity.accepted().build();
	}
}
