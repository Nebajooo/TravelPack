package com.travelpack.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PackingRequestDTO {
    private String city;
    private LocalDate startDate;
    private LocalDate endDate;
    private String activityType;
    private Integer numberOfTravelers;
}