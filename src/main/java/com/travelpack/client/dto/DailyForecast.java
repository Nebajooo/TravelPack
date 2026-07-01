package com.travelpack.client.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// ✅ This is self-contained, no imports needed besides Lombok
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DailyForecast {
    private String date;
    private Double maxTemp;
    private Double minTemp;
    private Double precipitationProbability;
    private Integer weatherCode;

    public String getWeatherCondition() {
        if (weatherCode == null) return "UNKNOWN";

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

    public boolean isRainyDay() {
        return precipitationProbability != null && precipitationProbability > 40;
    }

    public boolean isHotDay() {
        return maxTemp != null && maxTemp > 30;
    }

    public boolean isColdDay() {
        return minTemp != null && minTemp < 5;
    }

    public double getAverageTemp() {
        if (minTemp != null && maxTemp != null) {
            return (minTemp + maxTemp) / 2;
        }
        return maxTemp != null ? maxTemp : 0;
    }
}