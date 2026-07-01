package com.travelpack.dto.request;

import com.travelpack.domain.enums.ActivityType;
import jakarta.validation.constraints.*;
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

    @NotBlank(message = "City is required")
    @Size(min = 2, max = 100, message = "City name must be between 2 and 100 characters")
    private String city;

    @NotNull(message = "Start date is required")
    @FutureOrPresent(message = "Start date cannot be in the past")
    private LocalDate startDate;

    @NotNull(message = "End date is required")
    @Future(message = "End date cannot be in the past")
    private LocalDate endDate;

    @NotNull(message = "Activity type is required")
    private ActivityType activityType;

    @Min(value = 1, message = "Number of travelers must be at least 1")
    @Max(value = 10, message = "Number of travelers cannot exceed 10")
    private Integer numberOfTravelers = 1;

    private Boolean includeElectronics = true;
    private Boolean includeMedicalKit = true;
    private Boolean ecoFriendly = false;

    private String travelerType; // "ADULT", "CHILD", "SENIOR"
}