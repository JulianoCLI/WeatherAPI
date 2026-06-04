package com.julianocli.weatherapi.controller;

import com.julianocli.weatherapi.model.WeatherData;
import com.julianocli.weatherapi.service.WeatherService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class WeatherControllerTest {

    private MockMvc mockMvc;

    @Mock
    private WeatherService weatherService;

    @InjectMocks
    private WeatherController weatherController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(weatherController).build();
    }

    @Test
    void getWeather_Success() throws Exception {
        WeatherData mockData = new WeatherData("New York, NY", 22.0, 50.0, "Sunny");
        when(weatherService.getWeatherData("NewYork")).thenReturn(mockData);

        mockMvc.perform(get("/api/weather/NewYork")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.resolvedAddress").value("New York, NY"))
                .andExpect(jsonPath("$.temp").value(22.0))
                .andExpect(jsonPath("$.description").value("Sunny"));
    }

    @Test
    void getWeather_Error() throws Exception {
        when(weatherService.getWeatherData("Invalid")).thenThrow(new RuntimeException("Error"));

        // Standalone setup doesn't include global exception handler by default unless we add it
        // But we can just test that it propagates or manually add the handler
        mockMvc = MockMvcBuilders.standaloneSetup(weatherController)
                .setControllerAdvice(new com.julianocli.weatherapi.exception.GlobalExceptionHandler())
                .build();

        mockMvc.perform(get("/api/weather/Invalid"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Error"));
    }
}
