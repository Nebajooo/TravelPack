package com.travelpack.service.impl;

import com.travelpack.client.dto.DailyForecast;
import com.travelpack.client.dto.GeocodingResponse;
import com.travelpack.client.dto.WeatherApiResponse;
import com.travelpack.service.GeocodingService;
import com.travelpack.service.WeatherService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
public class WeatherServiceImpl implements WeatherService {

    @Autowired
    private RestClient openMeteoRestClient;

    @Autowired
    private GeocodingService geocodingService;

    @Override
    public List<DailyForecast> getWeatherForecast(String city, LocalDate startDate, LocalDate endDate) {
        log.info("Getting weather forecast for {} from {} to {}", city, startDate, endDate);

        // 1. Get coordinates
        GeocodingResponse.Result location = geocodingService.getCoordinates(city);
        double lat = location.getLatitude();
        double lon = location.getLongitude();

        // 2. Build API URL
        String url = UriComponentsBuilder.fromPath("/forecast")
                .queryParam("latitude", lat)
                .queryParam("longitude", lon)
                .queryParam("start_date", startDate)
                .queryParam("end_date", endDate)
                .queryParam("daily", "temperature_2m_max,temperature_2m_min,precipitation_probability_mean,weathercode")
                .queryParam("timezone", "auto")
                .build()
                .toUriString();

        try {
            // 3. Call API
            WeatherApiResponse response = openMeteoRestClient.get()
                    .uri(url)
                    .retrieve()
                    .body(WeatherApiResponse.class);

            if (response != null && response.getDaily() != null) {
                List<DailyForecast> forecasts = response.toDailyForecasts();
                log.info("Retrieved {} days of forecast for {}", forecasts.size(), city);
                return forecasts;
            } else {
                log.warn("No weather data returned for {}", city);
                return Collections.emptyList();
            }

        } catch (Exception e) {
            log.error("Error fetching weather for {}: {}", city, e.getMessage());
            // Return fallback data for development
            return generateFallbackForecast(startDate, endDate);
        }
    }

    @Override
    public String getPredominantWeather(List<DailyForecast> forecasts) {
        if (forecasts == null || forecasts.isEmpty()) {
            return "UNKNOWN";
        }

        // Count weather conditions
        Map<String, Long> conditionCount = forecasts.stream()
                .map(DailyForecast::getWeatherCondition)
                .collect(Collectors.groupingBy(condition -> condition, Collectors.counting()));

        // Find the most common condition
        return conditionCount.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("UNKNOWN");
    }

    @Override
    public Double getAverageTemperature(List<DailyForecast> forecasts) {
        if (forecasts == null || forecasts.isEmpty()) {
            return 20.0; // Default moderate temperature
        }

        double avg = forecasts.stream()
                .mapToDouble(DailyForecast::getAverageTemp)
                .average()
                .orElse(20.0);

        return Math.round(avg * 10) / 10.0; // Round to 1 decimal place
    }

    /**
     * Generate fallback forecast data for development/testing
     * when the API is unavailable
     */
    private List<DailyForecast> generateFallbackForecast(LocalDate startDate, LocalDate endDate) {
        List<DailyForecast> fallback = new ArrayList<>();
        LocalDate current = startDate;

        while (!current.isAfter(endDate)) {
            DailyForecast forecast = new DailyForecast();
            forecast.setDate(current.toString());
            forecast.setMaxTemp(22.0 + Math.random() * 10);
            forecast.setMinTemp(12.0 + Math.random() * 8);
            forecast.setPrecipitationProbability(Math.random() * 60);

            // Random weather codes
            int[] codes = {0, 1, 2, 3, 51, 61, 71};
            forecast.setWeatherCode(codes[(int)(Math.random() * codes.length)]);

            fallback.add(forecast);
            current = current.plusDays(1);
        }

        log.warn("Using fallback weather data for {} days", fallback.size());
        return fallback;
    }
}