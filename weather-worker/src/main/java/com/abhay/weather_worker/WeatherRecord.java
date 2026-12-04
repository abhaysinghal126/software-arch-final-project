package com.abhay.weather_worker;

import java.time.Instant;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class WeatherRecord {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String city;

	private Double temperature;

	private Instant createdAt;

	protected WeatherRecord() {
	}

	public WeatherRecord(String city, Double temperature, Instant createdAt) {
		this.city = city;
		this.temperature = temperature;
		this.createdAt = createdAt;
	}

	public Long getId() {
		return id;
	}

	public String getCity() {
		return city;
	}

	public Double getTemperature() {
		return temperature;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}
}
