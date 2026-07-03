package com.travelpack.service.impl;

import com.travelpack.client.OpenMeteoClient;
import com.travelpack.domain.enums.ActivityType;
import com.travelpack.domain.enums.Category;
import com.travelpack.dto.request.PackingRequestDTO;
import com.travelpack.dto.response.PackingItemDTO;
import com.travelpack.dto.response.PackingListResponseDTO;
import com.travelpack.dto.response.WeatherSummaryDTO;
import com.travelpack.service.PackingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

@Service
@Slf4j
public class PackingServiceImpl implements PackingService {

    @Autowired
    private OpenMeteoClient weatherClient;

    @Override
    public PackingListResponseDTO generatePackingList(PackingRequestDTO request) {
        log.info("Generating packing list for {} - {} to {}",
                request.getCity(), request.getStartDate(), request.getEndDate());

        // 1. Get REAL weather data
        Map<String, Object> weatherData = weatherClient.getWeatherForecast(
                request.getCity(),
                request.getStartDate(),
                request.getEndDate()
        );

        // 2. Analyze weather
        String predominantWeather = getPredominantWeather(weatherData);
        Double averageTemp = getAverageTemperature(weatherData);
        long durationDays = ChronoUnit.DAYS.between(request.getStartDate(), request.getEndDate()) + 1;

        // 3. Build weather summary
        WeatherSummaryDTO weatherSummary = buildWeatherSummary(weatherData, predominantWeather, averageTemp);

        // 4. Convert String to ActivityType enum
        ActivityType activityType = ActivityType.valueOf(request.getActivityType());

        // 5. Create categories with items based on REAL weather
        Map<String, List<PackingItemDTO>> categories = generatePackingItems(activityType, predominantWeather, averageTemp, durationDays, request.getNumberOfTravelers());

        // 6. Calculate totals
        int totalItems = 0;
        double totalWeight = 0;
        for (List<PackingItemDTO> items : categories.values()) {
            for (PackingItemDTO item : items) {
                totalItems += item.getRecommendedQuantity();
                totalWeight += item.getEstimatedWeightKg() * item.getRecommendedQuantity();
            }
        }

        // 7. Generate tips
        List<String> tips = generateTips(weatherData, predominantWeather, activityType);

        // 8. Build response
        return PackingListResponseDTO.builder()
                .city(request.getCity())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .durationDays((int) durationDays)
                .weatherSummary(weatherSummary)
                .categories(categories)
                .totalItems(totalItems)
                .estimatedWeightKg(Math.round(totalWeight * 10) / 10.0)
                .travelTips(tips)
                .shareableUrl("/packing-list/" + UUID.randomUUID().toString())
                .tripId(UUID.randomUUID().toString())
                .build();
    }

    private Map<String, List<PackingItemDTO>> generatePackingItems(ActivityType activity, String weather, Double temp, long durationDays, int travelers) {
        Map<String, List<PackingItemDTO>> categories = new LinkedHashMap<>();

        // ============================================
        // 1. CLOTHING - Based on Temperature
        // ============================================
        List<PackingItemDTO> clothing = new ArrayList<>();

        // ✅ YOUR CODE HERE - T-Shirts based on temperature
        clothing.add(PackingItemDTO.builder()
                .itemName(temp > 25 ? "T-Shirts" : "Long Sleeve Shirts")
                .category(Category.CLOTHING)
                .recommendedQuantity(temp > 25 ? 5 : 3)
                .priority(1)
                .notes(temp > 25 ? "Lightweight cotton" : "Long sleeve for cooler weather")
                .isEssential(true)
                .estimatedWeightKg(0.3)
                .isQuantityAdjustable(true)
                .build());

        // Pants/Shorts based on temperature
        clothing.add(PackingItemDTO.builder()
                .itemName(temp > 25 ? "Shorts" : "Jeans/Pants")
                .category(Category.CLOTHING)
                .recommendedQuantity(temp > 25 ? 3 : 2)
                .priority(2)
                .notes(temp > 25 ? "Comfortable shorts" : "Comfortable for travel")
                .isEssential(false)
                .estimatedWeightKg(temp > 25 ? 0.3 : 0.5)
                .isQuantityAdjustable(true)
                .build());

        // ✅ YOUR CODE HERE - Jacket for cooler weather
        if (temp < 20) {
            clothing.add(PackingItemDTO.builder()
                    .itemName(temp < 10 ? "Heavy Coat" : "Light Jacket")
                    .category(Category.CLOTHING)
                    .recommendedQuantity(1)
                    .priority(1)
                    .notes(temp < 10 ? "Warm winter coat" : "Light jacket for evenings")
                    .isEssential(true)
                    .estimatedWeightKg(temp < 10 ? 1.0 : 0.5)
                    .isQuantityAdjustable(false)
                    .build());
        }

        // Swimwear for beach or hot weather
        if (activity == ActivityType.BEACH || temp > 28) {
            clothing.add(PackingItemDTO.builder()
                    .itemName("Swimwear")
                    .category(Category.CLOTHING)
                    .recommendedQuantity(2)
                    .priority(1)
                    .notes("Quick-dry material")
                    .isEssential(true)
                    .estimatedWeightKg(0.2)
                    .isQuantityAdjustable(true)
                    .build());
        }

        // Hat for sun protection
        if (temp > 25 || activity == ActivityType.BEACH) {
            clothing.add(PackingItemDTO.builder()
                    .itemName("Wide-brim Hat")
                    .category(Category.CLOTHING)
                    .recommendedQuantity(1)
                    .priority(2)
                    .notes("UV protection")
                    .isEssential(false)
                    .estimatedWeightKg(0.2)
                    .isQuantityAdjustable(false)
                    .build());
        }

        // ✅ ADD MORE CLOTHING RULES HERE
        // Example: Scarf for cold weather
        if (temp < 10) {
            clothing.add(PackingItemDTO.builder()
                    .itemName("Scarf")
                    .category(Category.CLOTHING)
                    .recommendedQuantity(1)
                    .priority(2)
                    .notes("Warm accessory")
                    .isEssential(false)
                    .estimatedWeightKg(0.2)
                    .isQuantityAdjustable(false)
                    .build());
        }

        // Example: Gloves for very cold weather
        if (temp < 5) {
            clothing.add(PackingItemDTO.builder()
                    .itemName("Gloves")
                    .category(Category.CLOTHING)
                    .recommendedQuantity(1)
                    .priority(2)
                    .notes("Thermal gloves")
                    .isEssential(false)
                    .estimatedWeightKg(0.15)
                    .isQuantityAdjustable(false)
                    .build());
        }

        categories.put("CLOTHING", clothing);

        // ============================================
        // 2. FOOTWEAR
        // ============================================
        List<PackingItemDTO> footwear = new ArrayList<>();

        footwear.add(PackingItemDTO.builder()
                .itemName(activity == ActivityType.HIKING ? "Hiking Boots" : "Comfortable Shoes")
                .category(Category.FOOTWEAR)
                .recommendedQuantity(1)
                .priority(1)
                .notes(activity == ActivityType.HIKING ? "Waterproof with ankle support" : "Broken in for walking")
                .isEssential(true)
                .estimatedWeightKg(0.8)
                .isQuantityAdjustable(false)
                .build());

        // Flip flops for beach/hot weather
        if (activity == ActivityType.BEACH || temp > 25) {
            footwear.add(PackingItemDTO.builder()
                    .itemName("Flip Flops")
                    .category(Category.FOOTWEAR)
                    .recommendedQuantity(1)
                    .priority(3)
                    .notes("For beach/hotel")
                    .isEssential(false)
                    .estimatedWeightKg(0.3)
                    .isQuantityAdjustable(false)
                    .build());
        }

        // ✅ ADD: Waterproof shoes for rain
        if (weather.equalsIgnoreCase("RAIN") || weather.equalsIgnoreCase("HEAVY_RAIN")) {
            footwear.add(PackingItemDTO.builder()
                    .itemName("Waterproof Shoes")
                    .category(Category.FOOTWEAR)
                    .recommendedQuantity(1)
                    .priority(1)
                    .notes("Keep feet dry in rain")
                    .isEssential(true)
                    .estimatedWeightKg(0.8)
                    .isQuantityAdjustable(false)
                    .build());
        }

        // ✅ ADD: Snow boots for snow
        if (weather.equalsIgnoreCase("SNOW")) {
            footwear.add(PackingItemDTO.builder()
                    .itemName("Snow Boots")
                    .category(Category.FOOTWEAR)
                    .recommendedQuantity(1)
                    .priority(1)
                    .notes("Insulated and waterproof")
                    .isEssential(true)
                    .estimatedWeightKg(1.2)
                    .isQuantityAdjustable(false)
                    .build());
        }

        if (activity == ActivityType.HIKING) {
            footwear.add(PackingItemDTO.builder()
                    .itemName("Hiking Socks")
                    .category(Category.FOOTWEAR)
                    .recommendedQuantity(3)
                    .priority(1)
                    .notes("Merino wool recommended")
                    .isEssential(true)
                    .estimatedWeightKg(0.1)
                    .isQuantityAdjustable(true)
                    .build());
        }

        categories.put("FOOTWEAR", footwear);

        // ============================================
        // 3. GEAR - Umbrella for Rain
        // ============================================
        List<PackingItemDTO> gear = new ArrayList<>();

        // ✅ YOUR CODE HERE - Umbrella for rain
        if (weather.equalsIgnoreCase("RAIN") || weather.equalsIgnoreCase("HEAVY_RAIN")) {
            gear.add(PackingItemDTO.builder()
                    .itemName("Umbrella")
                    .category(Category.GEAR)
                    .recommendedQuantity(1)
                    .priority(1)
                    .notes("Compact travel umbrella")
                    .isEssential(true)
                    .estimatedWeightKg(0.3)
                    .isQuantityAdjustable(false)
                    .build());

            gear.add(PackingItemDTO.builder()
                    .itemName("Rain Jacket")
                    .category(Category.GEAR)
                    .recommendedQuantity(1)
                    .priority(1)
                    .notes("Lightweight waterproof jacket")
                    .isEssential(true)
                    .estimatedWeightKg(0.4)
                    .isQuantityAdjustable(false)
                    .build());
        }

        // Sunglasses for sunny weather
        if (temp > 20 || weather.equalsIgnoreCase("CLEAR")) {
            gear.add(PackingItemDTO.builder()
                    .itemName("Sunglasses")
                    .category(Category.GEAR)
                    .recommendedQuantity(1)
                    .priority(2)
                    .notes("UV protection")
                    .isEssential(false)
                    .estimatedWeightKg(0.1)
                    .isQuantityAdjustable(false)
                    .build());
        }

        // Water Bottle - always useful
        gear.add(PackingItemDTO.builder()
                .itemName("Reusable Water Bottle")
                .category(Category.GEAR)
                .recommendedQuantity(1)
                .priority(2)
                .notes("Stay hydrated")
                .isEssential(false)
                .estimatedWeightKg(0.2)
                .isQuantityAdjustable(false)
                .build());

        // Power Bank
        gear.add(PackingItemDTO.builder()
                .itemName("Power Bank")
                .category(Category.GEAR)
                .recommendedQuantity(1)
                .priority(2)
                .notes("For on-the-go charging")
                .isEssential(false)
                .estimatedWeightKg(0.2)
                .isQuantityAdjustable(false)
                .build());

        // ✅ ADD: Sun Hat for hot weather
        if (temp > 25) {
            gear.add(PackingItemDTO.builder()
                    .itemName("Sun Hat")
                    .category(Category.GEAR)
                    .recommendedQuantity(1)
                    .priority(2)
                    .notes("Protection from sun")
                    .isEssential(false)
                    .estimatedWeightKg(0.15)
                    .isQuantityAdjustable(false)
                    .build());
        }

        // ✅ ADD: Warm accessories for cold weather
        if (temp < 5) {
            gear.add(PackingItemDTO.builder()
                    .itemName("Hand Warmers")
                    .category(Category.GEAR)
                    .recommendedQuantity(1)
                    .priority(3)
                    .notes("Keep hands warm")
                    .isEssential(false)
                    .estimatedWeightKg(0.1)
                    .isQuantityAdjustable(false)
                    .build());
        }

        // Hiking backpack
        if (activity == ActivityType.HIKING) {
            gear.add(PackingItemDTO.builder()
                    .itemName("Hiking Backpack")
                    .category(Category.GEAR)
                    .recommendedQuantity(1)
                    .priority(1)
                    .notes("20-30L day pack")
                    .isEssential(true)
                    .estimatedWeightKg(0.8)
                    .isQuantityAdjustable(false)
                    .build());
        }

        categories.put("GEAR", gear);

        // ============================================
        // 4. TOILETRIES - Sunscreen for Sunny/Hot Weather
        // ============================================
        List<PackingItemDTO> toiletries = new ArrayList<>();

        // ✅ YOUR CODE HERE - Sunscreen for sunny/hot weather
        if (temp > 20 || weather.equalsIgnoreCase("CLEAR") || activity == ActivityType.BEACH) {
            toiletries.add(PackingItemDTO.builder()
                    .itemName("Sunscreen SPF 50+")
                    .category(Category.TOILETRIES)
                    .recommendedQuantity(1)
                    .priority(1)
                    .notes("Water-resistant")
                    .isEssential(true)
                    .estimatedWeightKg(0.2)
                    .isQuantityAdjustable(false)
                    .build());
        }

        // First Aid Kit - always good to have
        toiletries.add(PackingItemDTO.builder()
                .itemName("First Aid Kit")
                .category(Category.TOILETRIES)
                .recommendedQuantity(1)
                .priority(2)
                .notes("Basic medical supplies")
                .isEssential(false)
                .estimatedWeightKg(0.2)
                .isQuantityAdjustable(false)
                .build());

        // ✅ ADD: Lip balm for hot/sunny weather
        if (temp > 25 || weather.equalsIgnoreCase("CLEAR")) {
            toiletries.add(PackingItemDTO.builder()
                    .itemName("Lip Balm with SPF")
                    .category(Category.TOILETRIES)
                    .recommendedQuantity(1)
                    .priority(3)
                    .notes("Protect lips from sun")
                    .isEssential(false)
                    .estimatedWeightKg(0.05)
                    .isQuantityAdjustable(false)
                    .build());
        }

        // ✅ ADD: Moisturizer for cold weather
        if (temp < 5) {
            toiletries.add(PackingItemDTO.builder()
                    .itemName("Moisturizer")
                    .category(Category.TOILETRIES)
                    .recommendedQuantity(1)
                    .priority(3)
                    .notes("Prevent dry skin")
                    .isEssential(false)
                    .estimatedWeightKg(0.1)
                    .isQuantityAdjustable(false)
                    .build());
        }

        // Insect repellent for hiking/beach
        if (activity == ActivityType.HIKING || activity == ActivityType.BEACH) {
            toiletries.add(PackingItemDTO.builder()
                    .itemName("Insect Repellent")
                    .category(Category.TOILETRIES)
                    .recommendedQuantity(1)
                    .priority(2)
                    .notes("Protect against mosquitoes")
                    .isEssential(false)
                    .estimatedWeightKg(0.15)
                    .isQuantityAdjustable(false)
                    .build());
        }

        categories.put("TOILETRIES", toiletries);

        // ============================================
        // 5. ELECTRONICS
        // ============================================
        List<PackingItemDTO> electronics = new ArrayList<>();

        electronics.add(PackingItemDTO.builder()
                .itemName("Phone Charger")
                .category(Category.ELECTRONICS)
                .recommendedQuantity(1)
                .priority(1)
                .notes("With cable")
                .isEssential(true)
                .estimatedWeightKg(0.1)
                .isQuantityAdjustable(false)
                .build());

        // Laptop for business trips
        if (activity == ActivityType.BUSINESS) {
            electronics.add(PackingItemDTO.builder()
                    .itemName("Laptop")
                    .category(Category.ELECTRONICS)
                    .recommendedQuantity(1)
                    .priority(1)
                    .notes("With charger")
                    .isEssential(true)
                    .estimatedWeightKg(1.5)
                    .isQuantityAdjustable(false)
                    .build());
        }

        // Camera for sightseeing
        if (activity == ActivityType.CITY_SIGHTSEEING || activity == ActivityType.HIKING) {
            electronics.add(PackingItemDTO.builder()
                    .itemName("Camera")
                    .category(Category.ELECTRONICS)
                    .recommendedQuantity(1)
                    .priority(3)
                    .notes("Capture memories")
                    .isEssential(false)
                    .estimatedWeightKg(0.5)
                    .isQuantityAdjustable(false)
                    .build());
        }

        categories.put("ELECTRONICS", electronics);

        // ============================================
        // 6. DOCUMENTS
        // ============================================
        List<PackingItemDTO> documents = new ArrayList<>();

        documents.add(PackingItemDTO.builder()
                .itemName("Passport")
                .category(Category.DOCUMENTS)
                .recommendedQuantity(1)
                .priority(1)
                .notes("Check expiration date")
                .isEssential(true)
                .estimatedWeightKg(0.1)
                .isQuantityAdjustable(false)
                .build());

        documents.add(PackingItemDTO.builder()
                .itemName("Travel Insurance")
                .category(Category.DOCUMENTS)
                .recommendedQuantity(1)
                .priority(1)
                .notes("Print a copy")
                .isEssential(true)
                .estimatedWeightKg(0.05)
                .isQuantityAdjustable(false)
                .build());

        documents.add(PackingItemDTO.builder()
                .itemName("Flight Tickets")
                .category(Category.DOCUMENTS)
                .recommendedQuantity(1)
                .priority(1)
                .notes("Print or download")
                .isEssential(true)
                .estimatedWeightKg(0.05)
                .isQuantityAdjustable(false)
                .build());

        documents.add(PackingItemDTO.builder()
                .itemName("Hotel Booking")
                .category(Category.DOCUMENTS)
                .recommendedQuantity(1)
                .priority(1)
                .notes("Print confirmation")
                .isEssential(true)
                .estimatedWeightKg(0.05)
                .isQuantityAdjustable(false)
                .build());

        categories.put("DOCUMENTS", documents);

        // ============================================
        // 7. MEDICAL
        // ============================================
        List<PackingItemDTO> medical = new ArrayList<>();

        medical.add(PackingItemDTO.builder()
                .itemName("Personal Medications")
                .category(Category.MEDICAL)
                .recommendedQuantity(1)
                .priority(1)
                .notes("Prescription and OTC")
                .isEssential(true)
                .estimatedWeightKg(0.2)
                .isQuantityAdjustable(false)
                .build());

        categories.put("MEDICAL", medical);

        return categories;
    }
    private String getPredominantWeather(Map<String, Object> weatherData) {
        List<Integer> weatherCodes = (List<Integer>) weatherData.get("weatherCodes");
        if (weatherCodes == null || weatherCodes.isEmpty()) {
            return "CLEAR";
        }

        Map<String, Long> conditionCount = new HashMap<>();
        for (int code : weatherCodes) {
            String condition = weatherClient.getWeatherCondition(code);
            conditionCount.put(condition, conditionCount.getOrDefault(condition, 0L) + 1);
        }

        return conditionCount.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("CLEAR");
    }

    private Double getAverageTemperature(Map<String, Object> weatherData) {
        List<Double> maxTemps = (List<Double>) weatherData.get("maxTemps");
        List<Double> minTemps = (List<Double>) weatherData.get("minTemps");

        if (maxTemps == null || maxTemps.isEmpty()) {
            return 20.0;
        }

        double avg = 0;
        for (int i = 0; i < maxTemps.size(); i++) {
            double max = maxTemps.get(i);
            double min = minTemps != null && i < minTemps.size() ? minTemps.get(i) : max - 5;
            avg += (max + min) / 2;
        }
        return Math.round((avg / maxTemps.size()) * 10) / 10.0;
    }

    private WeatherSummaryDTO buildWeatherSummary(Map<String, Object> weatherData, String weather, Double avgTemp) {
        List<Double> maxTemps = (List<Double>) weatherData.get("maxTemps");
        List<Double> minTemps = (List<Double>) weatherData.get("minTemps");
        List<Double> precipProb = (List<Double>) weatherData.get("precipProb");

        double avgHigh = maxTemps != null && !maxTemps.isEmpty() ?
                maxTemps.stream().mapToDouble(Double::doubleValue).average().orElse(20.0) : 20.0;
        double avgLow = minTemps != null && !minTemps.isEmpty() ?
                minTemps.stream().mapToDouble(Double::doubleValue).average().orElse(15.0) : 15.0;

        long rainyDays = precipProb != null ?
                precipProb.stream().filter(p -> p > 40).count() : 0;

        return WeatherSummaryDTO.builder()
                .predominantCondition(weather)
                .averageTemp(avgTemp)
                .averageHighTemp(Math.round(avgHigh * 10) / 10.0)
                .averageLowTemp(Math.round(avgLow * 10) / 10.0)
                .rainyDays((int) rainyDays)
                .sunnyDays((int) (maxTemps != null ? maxTemps.size() - rainyDays : 0))
                .cloudyDays(0)
                .recommendation(generateWeatherRecommendation(weather, avgTemp))
                .packingAdvice(generatePackingAdvice(weather, avgTemp))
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

    private List<String> generateTips(Map<String, Object> weatherData, String weather, ActivityType activity) {
        List<String> tips = new ArrayList<>();
        tips.add("✅ Check weather forecast again before you leave");
        tips.add("✅ Pack versatile items that can be mixed and matched");
        tips.add("✅ Roll clothes to save space in your luggage");

        if (weather != null) {
            if (weather.equalsIgnoreCase("RAIN") || weather.equalsIgnoreCase("HEAVY_RAIN")) {
                tips.add("🌧️ Pack a compact umbrella and waterproof jacket");
            }
            if (weather.equalsIgnoreCase("SNOW")) {
                tips.add("❄️ Pack thermal wear and insulated boots");
            }
        }

        List<Double> maxTemps = (List<Double>) weatherData.get("maxTemps");
        if (maxTemps != null && maxTemps.stream().anyMatch(t -> t > 30)) {
            tips.add("☀️ Hot days ahead - bring sunscreen and stay hydrated");
        }

        if (maxTemps != null && maxTemps.stream().anyMatch(t -> t < 5)) {
            tips.add("❄️ Cold days ahead - pack warm layers and thermal wear");
        }

        if (activity == ActivityType.HIKING) {
            tips.add("🥾 Wear comfortable hiking shoes and bring extra socks");
        }

        if (activity == ActivityType.BEACH) {
            tips.add("🏖️ Bring waterproof bag for your electronics and valuables");
        }

        if (activity == ActivityType.BUSINESS) {
            tips.add("💼 Pack wrinkle-resistant clothing for meetings");
        }

        if (activity == ActivityType.SKIING) {
            tips.add("⛷️ Rent equipment locally to save luggage space");
        }

        tips.add("📱 Download offline maps of your destination");
        tips.add("💵 Notify your bank about international travel");
        tips.add("📸 Charge your camera before leaving");

        return tips;
    }
}