package com.travelpack.client.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

// ✅ This imports DailyForecast because it uses it
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WeatherApiResponse {
    private Double latitude;
    private Double longitude;
    private String timezone;
    private Daily daily;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Daily {
        private List<String> time;
        private List<Double> temperature_2m_max;
        private List<Double> temperature_2m_min;
        private List<Double> precipitation_probability_mean;
        private List<Integer> weathercode;
    }

    public List<DailyForecast> toDailyForecasts() {
        if (daily == null || daily.time == null) {
            return List.of();
        }

        List<DailyForecast> forecasts = new java.util.ArrayList<>();
        for (int i = 0; i < daily.time.size(); i++) {
            DailyForecast forecast = new DailyForecast();
            forecast.setDate(daily.time.get(i));

            if (daily.temperature_2m_max != null && i < daily.temperature_2m_max.size()) {
                forecast.setMaxTemp(daily.temperature_2m_max.get(i));
            }

            if (daily.temperature_2m_min != null && i < daily.temperature_2m_min.size()) {
                forecast.setMinTemp(daily.temperature_2m_min.get(i));
            }

            if (daily.precipitation_probability_mean != null && i < daily.precipitation_probability_mean.size()) {
                forecast.setPrecipitationProbability(daily.precipitation_probability_mean.get(i));
            }

            if (daily.weathercode != null && i < daily.weathercode.size()) {
                forecast.setWeatherCode(daily.weathercode.get(i));
            }

            forecasts.add(forecast);
        }
        return forecasts;
    }
}