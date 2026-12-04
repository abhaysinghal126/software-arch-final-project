package com.abhay.weather_worker;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WeatherController {

	private final WeatherRecordRepository repository;

	public WeatherController(WeatherRecordRepository repository) {
		this.repository = repository;
	}

	@GetMapping("/weather")
	public List<WeatherRecord> all() {
		return repository.findAll();
	}
}
