package com.travelpack.service;

import com.travelpack.client.dto.DailyForecast;
import java.time.LocalDate;
import java.util.List;

public interface WeatherService {
    List<DailyForecast> getWeatherForecast(String city, LocalDate startDate, LocalDate endDate);


    String getPredominantWeather(List<DailyForecast> forecasts);

    Double getAverageTemperature(List<DailyForecast> forecasts);
}