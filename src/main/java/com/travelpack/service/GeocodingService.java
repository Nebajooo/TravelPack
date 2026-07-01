package com.travelpack.service;
import com.travelpack.client.dto.GeocodingResponse;
public interface GeocodingService {
    GeocodingResponse.Result getCoordinates(String city);
}