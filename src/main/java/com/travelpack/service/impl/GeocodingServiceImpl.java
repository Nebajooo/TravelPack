package com.travelpack.service.impl;

import com.travelpack.client.dto.GeocodingResponse;
import com.travelpack.service.GeocodingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

@Service
@Slf4j
public class GeocodingServiceImpl implements GeocodingService {

    @Autowired
    private RestClient geocodingRestClient;

    @Override
    public GeocodingResponse.Result getCoordinates(String city) {
        log.info("Geocoding city: {}", city);

        try {
            String url = UriComponentsBuilder.fromPath("/search")
                    .queryParam("name", city)
                    .queryParam("count", 1)
                    .queryParam("language", "en")
                    .queryParam("format", "json")
                    .build()
                    .toUriString();

            GeocodingResponse response = geocodingRestClient.get()
                    .uri(url)
                    .retrieve()
                    .body(GeocodingResponse.class);

            if (response != null && response.getFirstResult() != null) {
                GeocodingResponse.Result result = response.getFirstResult();
                log.info("Found coordinates for {}: lat={}, lon={}",
                        city, result.getLatitude(), result.getLongitude());
                return result;
            } else {
                log.error("City not found: {}", city);
                throw new RuntimeException("City not found: " + city);
            }

        } catch (Exception e) {
            log.error("Error geocoding city {}: {}", city, e.getMessage());
            throw new RuntimeException("Failed to get coordinates for: " + city, e);
        }
    }
}