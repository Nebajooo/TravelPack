package com.travelpack.service.impl;

import com.travelpack.domain.entity.PackingRule;
import com.travelpack.domain.enums.Category;
import com.travelpack.dto.request.PackingRequestDTO;
import com.travelpack.dto.response.PackingItemDTO;
import com.travelpack.dto.response.PackingListResponseDTO;
import com.travelpack.dto.response.WeatherSummaryDTO;
import com.travelpack.repository.PackingRuleRepository;
import com.travelpack.service.PackingService;
import com.travelpack.service.WeatherService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
        import java.util.stream.Collectors;

@Service
@Slf4j
public class PackingServiceImpl implements PackingService {

    @Autowired
    private PackingRuleRepository packingRuleRepository;

    @Autowired
    private WeatherService weatherService;

    @Override
    public PackingListResponseDTO generatePackingList(PackingRequestDTO request) {
        log.info("Generating packing list for {} - {} to {}",
                request.getCity(), request.getStartDate(), request.getEndDate());

        // 1. Get weather forecast
        var forecasts = weatherService.getWeatherForecast(
                request.getCity(),
                request.getStartDate(),
                request.getEndDate()
        );

        // 2. Analyze weather
        String predominantWeather = weatherService.getPredominantWeather(forecasts);
        Double averageTemp = weatherService.getAverageTemperature(forecasts);
        long durationDays = ChronoUnit.DAYS.between(request.getStartDate(), request.getEndDate()) + 1;

        // 3. Build weather summary
        WeatherSummaryDTO weatherSummary = buildWeatherSummary(forecasts, predominantWeather, averageTemp);

        // 4. Find matching packing rules
        List<PackingRule> rules = packingRuleRepository
                .findByWeatherConditionAndActivityType(predominantWeather, request.getActivityType());

        // 5. If no exact match, try to find rules for the activity
        if (rules.isEmpty()) {
            log.info("No exact weather match, falling back to activity rules");
            rules = packingRuleRepository.findByActivityType(request.getActivityType());
        }

        // 6. If still empty, use default rules
        if (rules.isEmpty()) {
            log.warn("No rules found, using general travel essentials");
            rules = getDefaultRules();
        }

        // 7. Convert rules to DTOs and adjust quantities
        List<PackingItemDTO> items = rules.stream()
                .map(rule -> convertToItemDTO(rule, durationDays))
                .collect(Collectors.toList());

        // 8. Group by category
        Map<String, List<PackingItemDTO>> categorizedItems = items.stream()
                .collect(Collectors.groupingBy(
                        item -> item.getCategory().name(),
                        LinkedHashMap::new,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream()
                                        .sorted(Comparator.comparing(PackingItemDTO::getPriority))
                                        .collect(Collectors.toList())
                        )
                ));

        // 9. Calculate totals
        int totalItems = items.size();
        double totalWeight = calculateTotalWeight(items);

        // 10. Generate tips
        List<String> tips = generateTips(forecasts, predominantWeather, request.getActivityType());

        // 11. Build and return response
        return PackingListResponseDTO.builder()
                .city(request.getCity())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .durationDays((int) durationDays)
                .weatherSummary(weatherSummary)
                .categories(categorizedItems)
                .totalItems(totalItems)
                .estimatedWeightKg(Math.round(totalWeight * 10) / 10.0)
                .travelTips(tips)
                .shareableUrl("/packing-list/" + UUID.randomUUID().toString())
                .tripId(UUID.randomUUID().toString())
                .build();
    }

    private PackingItemDTO convertToItemDTO(PackingRule rule, long durationDays) {
        int quantity = rule.getBaseQuantity() != null ? rule.getBaseQuantity() : 1;

        // Adjust quantity based on trip duration (for clothing)
        if (rule.getQuantityAdjustable() != null && rule.getQuantityAdjustable()) {
            quantity = (int) Math.min(durationDays / 2 + 1, 7);
            if (quantity < 2) quantity = 2;
        }

        return PackingItemDTO.builder()
                .itemName(rule.getItemName())
                .category(rule.getCategory())
                .recommendedQuantity(quantity)
                .priority(rule.getPriority())
                .notes(rule.getNotes())
                .isEssential(rule.getPriority() <= 2)
                .estimatedWeightKg(getWeightByCategory(rule.getCategory()))
                .isQuantityAdjustable(rule.getQuantityAdjustable())
                .build();
    }

    private WeatherSummaryDTO buildWeatherSummary(
            List<com.travelpack.client.dto.DailyForecast> forecasts,
            String predominantWeather,
            Double averageTemp) {

        return WeatherSummaryDTO.builder()
                .predominantCondition(predominantWeather)
                .averageTemp(averageTemp)
                .averageHighTemp(forecasts.stream()
                        .mapToDouble(com.travelpack.client.dto.DailyForecast::getMaxTemp)
                        .average()
                        .orElse(20.0))
                .averageLowTemp(forecasts.stream()
                        .mapToDouble(com.travelpack.client.dto.DailyForecast::getMinTemp)
                        .average()
                        .orElse(15.0))
                .rainyDays((int) forecasts.stream()
                        .filter(com.travelpack.client.dto.DailyForecast::isRainyDay)
                        .count())
                .sunnyDays((int) forecasts.stream()
                        .filter(f -> "CLEAR".equals(f.getWeatherCondition()))
                        .count())
                .cloudyDays((int) forecasts.stream()
                        .filter(f -> "PARTLY_CLOUDY".equals(f.getWeatherCondition()) || "FOGGY".equals(f.getWeatherCondition()))
                        .count())
                .dailyForecasts(forecasts.stream()
                        .map(f -> String.format("%s: %.1f°C (%.0f%% rain)",
                                f.getDate(), f.getAverageTemp(), f.getPrecipitationProbability()))
                        .collect(Collectors.toList()))
                .recommendation(generateWeatherRecommendation(predominantWeather, averageTemp))
                .packingAdvice(generatePackingAdvice(predominantWeather, averageTemp))
                .build();
    }

    private String generateWeatherRecommendation(String weather, Double temp) {
        if (weather == null) return "Weather forecast unavailable";

        return switch (weather.toUpperCase()) {
            case "CLEAR" -> "☀️ Perfect weather for outdoor activities!";
            case "RAIN", "HEAVY_RAIN" -> "🌧️ Rain expected, bring waterproof gear";
            case "SNOW" -> "❄️ Snowy conditions, dress warmly";
            case "WINDY" -> "💨 Windy conditions, pack wind-resistant layers";
            case "FOGGY" -> "🌫️ Foggy conditions, be careful if driving";
            default -> "Mixed weather conditions, pack versatile items";
        };
    }

    private String generatePackingAdvice(String weather, Double temp) {
        if (temp == null) return "Check weather forecast before packing";

        if (temp > 30) return "🔥 Hot weather: pack light, breathable fabrics and sunscreen";
        if (temp > 20) return "☀️ Warm weather: pack t-shirts, shorts, and sun protection";
        if (temp > 10) return "🌤️ Mild weather: pack layers and a light jacket";
        if (temp > 0) return "🥶 Cool weather: pack warm layers, coat, and accessories";
        return "❄️ Freezing weather: pack heavy winter gear, thermal wear, and snow boots";
    }

    private double getWeightByCategory(Category category) {
        return switch (category) {
            case CLOTHING -> 0.3;
            case FOOTWEAR -> 0.8;
            case GEAR -> 0.5;
            case TOILETRIES -> 0.2;
            case ELECTRONICS -> 0.5;
            case DOCUMENTS -> 0.1;
            case MEDICAL -> 0.2;
            default -> 0.3;
        };
    }

    private double calculateTotalWeight(List<PackingItemDTO> items) {
        return items.stream()
                .mapToDouble(item -> item.getEstimatedWeightKg() * item.getRecommendedQuantity())
                .sum();
    }

    private List<PackingRule> getDefaultRules() {
        // Return a default set of travel essentials
        PackingRule rule1 = new PackingRule();
        rule1.setItemName("Passport");
        rule1.setCategory(Category.DOCUMENTS);
        rule1.setPriority(1);
        rule1.setNotes("Check expiration date");
        rule1.setBaseQuantity(1);
        rule1.setQuantityAdjustable(false);

        PackingRule rule2 = new PackingRule();
        rule2.setItemName("Phone Charger");
        rule2.setCategory(Category.ELECTRONICS);
        rule2.setPriority(1);
        rule2.setNotes("With cable");
        rule2.setBaseQuantity(1);
        rule2.setQuantityAdjustable(false);

        PackingRule rule3 = new PackingRule();
        rule3.setItemName("First Aid Kit");
        rule3.setCategory(Category.MEDICAL);
        rule3.setPriority(2);
        rule3.setNotes("Basic medical supplies");
        rule3.setBaseQuantity(1);
        rule3.setQuantityAdjustable(false);

        return Arrays.asList(rule1, rule2, rule3);
    }

    private List<String> generateTips(
            List<com.travelpack.client.dto.DailyForecast> forecasts,
            String weather,
            com.travelpack.domain.enums.ActivityType activity) {

        List<String> tips = new ArrayList<>();

        tips.add("Check weather forecast again before you leave");

        if (weather != null && weather.equalsIgnoreCase("RAIN")) {
            tips.add("🌧️ Pack a compact umbrella and waterproof jacket");
        }

        if (forecasts.stream().anyMatch(f -> f.getMaxTemp() > 30)) {
            tips.add("☀️ Hot days ahead - bring sunscreen and stay hydrated");
        }

        if (forecasts.stream().anyMatch(f -> f.getMinTemp() < 5)) {
            tips.add("❄️ Cold days ahead - pack warm layers and thermal wear");
        }

        if (activity == com.travelpack.domain.enums.ActivityType.HIKING) {
            tips.add("🥾 Wear comfortable hiking shoes and bring extra socks");
        }

        if (activity == com.travelpack.domain.enums.ActivityType.BEACH) {
            tips.add("🏖️ Bring waterproof bag for your electronics and valuables");
        }

        tips.add("Pack versatile items that can be mixed and matched");
        tips.add("Roll clothes to save space in your luggage");

        if (weather != null && weather.equalsIgnoreCase("WINDY")) {
            tips.add("💨 Windy conditions - pack a windbreaker or jacket");
        }

        return tips;
    }
}