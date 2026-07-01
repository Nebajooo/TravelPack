package com.travelpack.client.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GeocodingResponse {
    private List<Result> results;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Result {
        private Long id;
        private String name;
        private Double latitude;
        private Double longitude;
        private String country;
        private String admin1; // State/Province
        private Integer population;
    }

    public Result getFirstResult() {
        return results != null && !results.isEmpty() ? results.get(0) : null;
    }
}