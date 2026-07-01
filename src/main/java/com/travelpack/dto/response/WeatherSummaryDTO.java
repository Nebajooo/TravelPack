package com.travelpack.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WeatherSummaryDTO {
    private String predominantCondition;
    private Double averageHighTemp;
    private Double averageLowTemp;
    private Double averageTemp;
    private Integer rainyDays;
    private Integer sunnyDays;
    private Integer cloudyDays;
    private List<String> dailyForecasts;
    private String recommendation;
    private String packingAdvice;
}