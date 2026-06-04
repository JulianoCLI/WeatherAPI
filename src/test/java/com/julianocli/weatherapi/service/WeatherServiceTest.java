package com.julianocli.weatherapi.service;

import com.julianocli.weatherapi.model.WeatherData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class WeatherServiceTest {

    @Mock
    private RestTemplate restTemplate;

    private WeatherService weatherService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        weatherService = new WeatherService(restTemplate);
        
        // Use reflection to set private fields normally populated by @Value
        try {
            var apiKeyField = WeatherService.class.getDeclaredField("apiKey");
            apiKeyField.setAccessible(true);
            apiKeyField.set(weatherService, "test-key");

            var apiUrlField = WeatherService.class.getDeclaredField("apiUrl");
            apiUrlField.setAccessible(true);
            apiUrlField.set(weatherService, "https://api.test.com/");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void getWeatherData_Success() {
        // Mock response
        Map<String, Object> mockResponse = new HashMap<>();
        mockResponse.put("resolvedAddress", "London, UK");
        Map<String, Object> currentConditions = new HashMap<>();
        currentConditions.put("temp", 15.5);
        currentConditions.put("humidity", 80.0);
        currentConditions.put("conditions", "Cloudy");
        mockResponse.put("currentConditions", currentConditions);

        when(restTemplate.getForObject(anyString(), eq(Map.class))).thenReturn(mockResponse);

        WeatherData data = weatherService.getWeatherData("London");

        assertNotNull(data);
        assertEquals("London, UK", data.getResolvedAddress());
        assertEquals(15.5, data.getTemp());
        assertEquals(80.0, data.getHumidity());
        assertEquals("Cloudy", data.getDescription());
    }

    @Test
    void getWeatherData_Error() {
        when(restTemplate.getForObject(anyString(), eq(Map.class))).thenThrow(new RuntimeException("API Down"));

        Exception exception = assertThrows(RuntimeException.class, () -> {
            weatherService.getWeatherData("London");
        });

        assertTrue(exception.getMessage().contains("Error fetching weather data"));
    }
}
