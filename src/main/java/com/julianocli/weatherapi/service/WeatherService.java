package com.julianocli.weatherapi.service;

import com.julianocli.weatherapi.model.WeatherData;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Map;

@Service
public class WeatherService {

    private final RestTemplate restTemplate;

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.url}")
    private String apiUrl;

    public WeatherService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Cacheable(value = "weather", key = "#city")
    public WeatherData getWeatherData(String city) {
        String url = UriComponentsBuilder.fromUriString(apiUrl)
                .path(city)
                .queryParam("unitGroup", "metric")
                .queryParam("key", apiKey)
                .queryParam("contentType", "json")
                .toUriString();

        try {
            Map<String, Object> response = restTemplate.getForObject(url, Map.class);
            if (response == null || !response.containsKey("currentConditions")) {
                throw new RuntimeException("Invalid response from weather API");
            }

            String resolvedAddress = (String) response.get("resolvedAddress");
            Map<String, Object> currentConditions = (Map<String, Object>) response.get("currentConditions");
            
            Double temp = Double.valueOf(currentConditions.get("temp").toString());
            Double humidity = Double.valueOf(currentConditions.get("humidity").toString());
            String description = (String) currentConditions.get("conditions");

            return new WeatherData(resolvedAddress, temp, humidity, description);
        } catch (Exception e) {
            throw new RuntimeException("Error fetching weather data: " + e.getMessage());
        }
    }
}
