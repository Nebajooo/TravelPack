package com.travelpack.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@Slf4j
public class GeocodingClient {

    private final RestClient restClient;
    private final ObjectMapper objectMapper;

    public GeocodingClient() {
        this.restClient = RestClient.builder()
                .baseUrl("https://geocoding-api.open-meteo.com/v1")
                .build();
        this.objectMapper = new ObjectMapper();
    }

    public double[] getCoordinates(String city) {
        log.info("Getting coordinates for city: {}", city);

        try {
            String response = restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/search")
                            .queryParam("name", city)
                            .queryParam("count", 1)
                            .queryParam("language", "en")
                            .queryParam("format", "json")
                            .build())
                    .retrieve()
                    .body(String.class);

            JsonNode root = objectMapper.readTree(response);
            JsonNode results = root.path("results");

            if (results.isArray() && results.size() > 0) {
                double lat = results.get(0).path("latitude").asDouble();
                double lon = results.get(0).path("longitude").asDouble();
                log.info("Found coordinates for {}: lat={}, lon={}", city, lat, lon);
                return new double[]{lat, lon};
            } else {
                log.warn("City not found: {}, using default coordinates", city);
                return new double[]{48.8566, 2.3522}; // Paris default
            }

        } catch (Exception e) {
            log.error("Error geocoding city {}: {}", city, e.getMessage());
            return new double[]{48.8566, 2.3522}; // Paris default
        }
    }
}