package com.travelpack.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PackingListResponseDTO {
    private String city;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer durationDays;
    private WeatherSummaryDTO weatherSummary;
    private Map<String, List<PackingItemDTO>> categories;
    private Integer totalItems;
    private Double estimatedWeightKg;
    private List<String> travelTips;
    private String shareableUrl;
    private String tripId;
}