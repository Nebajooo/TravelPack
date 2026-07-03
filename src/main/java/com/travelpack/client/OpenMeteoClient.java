package com.travelpack.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.time.LocalDate;
import java.util.*;

@Component
@Slf4j
public class OpenMeteoClient {

    private final RestClient restClient;
    private final ObjectMapper objectMapper;

    @Autowired
    private GeocodingClient geocodingClient;

    public OpenMeteoClient() {
        this.restClient = RestClient.builder()
                .baseUrl("https://api.open-meteo.com/v1")
                .build();
        this.objectMapper = new ObjectMapper();
    }

    public Map<String, Object> getWeatherForecast(String city, LocalDate startDate, LocalDate endDate) {
        log.info("Fetching real weather for {} from {} to {}", city, startDate, endDate);

        try {
            // Get coordinates
            double[] coords = geocodingClient.getCoordinates(city);
            double lat = coords[0];
            double lon = coords[1];

            // Build URL
            String url = String.format(
                    "/forecast?latitude=%f&longitude=%f&start_date=%s&end_date=%s&daily=temperature_2m_max,temperature_2m_min,precipitation_probability_mean,weathercode&timezone=auto",
                    lat, lon, startDate, endDate, endDate
            );

            String response = restClient.get()
                    .uri(url)
                    .retrieve()
                    .body(String.class);

            return parseWeatherResponse(response);

        } catch (Exception e) {
            log.error("Error fetching real weather: {}", e.getMessage());
            return generateFallbackWeather(startDate, endDate);
        }
    }

    private Map<String, Object> parseWeatherResponse(String response) {
        try {
            JsonNode root = objectMapper.readTree(response);
            JsonNode daily = root.path("daily");

            Map<String, Object> result = new HashMap<>();
            List<String> dates = new ArrayList<>();
            List<Double> maxTemps = new ArrayList<>();
            List<Double> minTemps = new ArrayList<>();
            List<Double> precipProb = new ArrayList<>();
            List<Integer> weatherCodes = new ArrayList<>();

            JsonNode timeNode = daily.path("time");
            JsonNode maxTempNode = daily.path("temperature_2m_max");
            JsonNode minTempNode = daily.path("temperature_2m_min");
            JsonNode precipNode = daily.path("precipitation_probability_mean");
            JsonNode weatherCodeNode = daily.path("weathercode");

            for (int i = 0; i < timeNode.size(); i++) {
                dates.add(timeNode.get(i).asText());
                maxTemps.add(maxTempNode.get(i).asDouble());
                minTemps.add(minTempNode.get(i).asDouble());
                precipProb.add(precipNode.get(i).asDouble());
                weatherCodes.add(weatherCodeNode.get(i).asInt());
            }

            result.put("dates", dates);
            result.put("maxTemps", maxTemps);
            result.put("minTemps", minTemps);
            result.put("precipProb", precipProb);
            result.put("weatherCodes", weatherCodes);
            result.put("isFallback", false);

            log.info("Successfully fetched real weather data for {} days", dates.size());
            return result;

        } catch (Exception e) {
            log.error("Error parsing weather response: {}", e.getMessage());
            return Collections.emptyMap();
        }
    }

    private Map<String, Object> generateFallbackWeather(LocalDate startDate, LocalDate endDate) {
        log.warn("Using fallback weather data");

        Map<String, Object> result = new HashMap<>();
        List<String> dates = new ArrayList<>();
        List<Double> maxTemps = new ArrayList<>();
        List<Double> minTemps = new ArrayList<>();
        List<Double> precipProb = new ArrayList<>();
        List<Integer> weatherCodes = new ArrayList<>();

        LocalDate current = startDate;
        while (!current.isAfter(endDate)) {
            dates.add(current.toString());
            maxTemps.add(22.0 + Math.random() * 10);
            minTemps.add(12.0 + Math.random() * 8);
            precipProb.add(Math.random() * 60);
            weatherCodes.add((int)(Math.random() * 10));
            current = current.plusDays(1);
        }

        result.put("dates", dates);
        result.put("maxTemps", maxTemps);
        result.put("minTemps", minTemps);
        result.put("precipProb", precipProb);
        result.put("weatherCodes", weatherCodes);
        result.put("isFallback", true);

        return result;
    }

    public String getWeatherCondition(int weatherCode) {
        return switch (weatherCode) {
            case 0, 1 -> "CLEAR";
            case 2, 3 -> "PARTLY_CLOUDY";
            case 45, 48 -> "FOGGY";
            case 51, 53, 55, 56, 57, 61, 63, 65, 80, 81, 82 -> "RAIN";
            case 71, 73, 75, 77, 85, 86 -> "SNOW";
            case 95, 96, 99 -> "THUNDERSTORM";
            default -> "UNKNOWN";
        };
    }

    public boolean isRainyDay(double precipProb) {
        return precipProb > 40;
    }

    public boolean isHotDay(double temp) {
        return temp > 30;
    }

    public boolean isColdDay(double temp) {
        return temp < 5;
    }
}