package com.julianocli.weatherapi.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;

@JsonIgnoreProperties(ignoreUnknown = true)
public class WeatherData implements Serializable {
    private String resolvedAddress;
    private Double temp;
    private Double humidity;
    private String description;

    public WeatherData() {}

    public WeatherData(String resolvedAddress, Double temp, Double humidity, String description) {
        this.resolvedAddress = resolvedAddress;
        this.temp = temp;
        this.humidity = humidity;
        this.description = description;
    }

    public String getResolvedAddress() {
        return resolvedAddress;
    }

    public void setResolvedAddress(String resolvedAddress) {
        this.resolvedAddress = resolvedAddress;
    }

    public Double getTemp() {
        return temp;
    }

    public void setTemp(Double temp) {
        this.temp = temp;
    }

    public Double getHumidity() {
        return humidity;
    }

    public void setHumidity(Double humidity) {
        this.humidity = humidity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
