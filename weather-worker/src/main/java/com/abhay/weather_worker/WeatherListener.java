package com.abhay.weather_worker;

import java.time.Instant;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import tools.jackson.databind.JsonNode;

@Component
public class WeatherListener {

	private static final Logger log = LoggerFactory.getLogger(WeatherListener.class);
	private static final String GEOCODING_URL = "https://geocoding-api.open-meteo.com/v1/search?name={city}&count=1";
	private static final String FORECAST_URL = "https://api.open-meteo.com/v1/forecast?latitude={lat}&longitude={lon}&current_weather=true";

	private final RestClient restClient = RestClient.create();
	private final WeatherRecordRepository repository;

	public WeatherListener(WeatherRecordRepository repository) {
		this.repository = repository;
	}

	@JmsListener(destination = "topic.abhay.weather")
	public void onMessage(String city) {
		try {
			JsonNode geo = restClient.get()
					.uri(GEOCODING_URL, city)
					.retrieve()
					.body(JsonNode.class);

			JsonNode results = geo == null ? null : geo.get("results");
			if (results == null || results.isEmpty()) {
				log.warn("No geocoding result for city: {}", city);
				return;
			}

			double lat = results.get(0).get("latitude").asDouble();
			double lon = results.get(0).get("longitude").asDouble();

			JsonNode forecast = restClient.get()
					.uri(FORECAST_URL, lat, lon)
					.retrieve()
					.body(JsonNode.class);

			double temperature = forecast.path("current_weather").path("temperature").asDouble();

			repository.save(new WeatherRecord(city, temperature, Instant.now()));
		} catch (Exception e) {
			log.error("Failed to process weather request for city: {}", city, e);
		}
	}
}
