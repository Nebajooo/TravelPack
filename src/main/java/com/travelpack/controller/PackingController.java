package com.travelpack.controller;

import com.travelpack.dto.request.PackingRequestDTO;
import com.travelpack.dto.response.PackingItemDTO;
import com.travelpack.dto.response.PackingListResponseDTO;
import com.travelpack.service.PackingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@RestController
@Slf4j
public class PackingController {

    @Autowired
    private PackingService packingService;




    // ============================================
    // TEST ENDPOINT
    // ============================================

    @GetMapping("/v1/packing/test")
    public Map<String, Object> test() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "OK");
        response.put("message", "🚀 Packing API is working!");
        response.put("timestamp", LocalDateTime.now().toString());
        return response;
    }

    // ============================================
    // MAIN GENERATE ENDPOINT
    // ============================================

    @PostMapping("/v1/packing/generate")
    public Map<String, Object> generatePackingList(@RequestBody Map<String, Object> request) {
        try {
            // Extract request data
            String city = request.get("city") != null ? request.get("city").toString() : "Unknown";

            // Parse dates
            LocalDate startDate = LocalDate.parse(request.get("startDate").toString());
            LocalDate endDate = LocalDate.parse(request.get("endDate").toString());
            String activityType = request.get("activityType") != null ? request.get("activityType").toString() : "CITY_SIGHTSEEING";
            int travelers = request.get("numberOfTravelers") != null ?
                    Integer.parseInt(request.get("numberOfTravelers").toString()) : 1;

            // Validate
            if (city == null || city.isEmpty()) {
                return errorResponse("City is required");
            }
            if (startDate == null || endDate == null) {
                return errorResponse("Start date and end date are required");
            }
            if (startDate.isAfter(endDate)) {
                return errorResponse("Start date cannot be after end date");
            }

            // Build request DTO
            PackingRequestDTO packingRequest = PackingRequestDTO.builder()
                    .city(city)
                    .startDate(startDate)
                    .endDate(endDate)
                    .activityType(activityType)
                    .numberOfTravelers(travelers)
                    .build();

            // Generate packing list
            PackingListResponseDTO packingList = packingService.generatePackingList(packingRequest);

            // Build response
            Map<String, Object> response = new LinkedHashMap<>();
            response.put("success", true);
            response.put("message", "Packing list generated successfully");
            response.put("data", convertToMap(packingList));
            response.put("timestamp", LocalDateTime.now().toString());

            return response;

        } catch (Exception e) {
            log.error("Error generating packing list: {}", e.getMessage(), e);
            return errorResponse("Failed to generate packing list: " + e.getMessage());
        }
    }

    // ============================================
    // HELPER METHODS
    // ============================================

    private Map<String, Object> errorResponse(String message) {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("success", false);
        response.put("message", message);
        response.put("timestamp", LocalDateTime.now().toString());
        return response;
    }

    private Map<String, Object> convertToMap(PackingListResponseDTO dto) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("city", dto.getCity());
        map.put("startDate", dto.getStartDate());
        map.put("endDate", dto.getEndDate());
        map.put("durationDays", dto.getDurationDays());
        map.put("totalItems", dto.getTotalItems());
        map.put("estimatedWeightKg", dto.getEstimatedWeightKg());
        map.put("travelTips", dto.getTravelTips());
        map.put("shareableUrl", dto.getShareableUrl());
        map.put("tripId", dto.getTripId());

        // Weather Summary
        if (dto.getWeatherSummary() != null) {
            Map<String, Object> weather = new LinkedHashMap<>();
            weather.put("predominantCondition", dto.getWeatherSummary().getPredominantCondition());
            weather.put("averageTemp", dto.getWeatherSummary().getAverageTemp());
            weather.put("averageHighTemp", dto.getWeatherSummary().getAverageHighTemp());
            weather.put("averageLowTemp", dto.getWeatherSummary().getAverageLowTemp());
            weather.put("rainyDays", dto.getWeatherSummary().getRainyDays());
            weather.put("sunnyDays", dto.getWeatherSummary().getSunnyDays());
            weather.put("cloudyDays", dto.getWeatherSummary().getCloudyDays());
            weather.put("recommendation", dto.getWeatherSummary().getRecommendation());
            weather.put("packingAdvice", dto.getWeatherSummary().getPackingAdvice());
            map.put("weatherSummary", weather);
        }

        // Categories
        if (dto.getCategories() != null) {
            Map<String, List<Map<String, Object>>> categories = new LinkedHashMap<>();
            for (Map.Entry<String, List<PackingItemDTO>> entry : dto.getCategories().entrySet()) {
                List<Map<String, Object>> items = new ArrayList<>();
                for (PackingItemDTO item : entry.getValue()) {
                    Map<String, Object> itemMap = new LinkedHashMap<>();
                    itemMap.put("itemName", item.getItemName());
                    itemMap.put("category", item.getCategory());
                    itemMap.put("recommendedQuantity", item.getRecommendedQuantity());
                    itemMap.put("priority", item.getPriority());
                    itemMap.put("notes", item.getNotes());
                    itemMap.put("isEssential", item.getIsEssential());
                    itemMap.put("estimatedWeightKg", item.getEstimatedWeightKg());
                    itemMap.put("isQuantityAdjustable", item.getIsQuantityAdjustable());
                    items.add(itemMap);
                }
                categories.put(entry.getKey(), items);
            }
            map.put("categories", categories);
        }

        return map;
    }
}