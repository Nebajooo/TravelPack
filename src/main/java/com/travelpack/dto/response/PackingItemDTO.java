package com.travelpack.dto.response;

import com.travelpack.domain.enums.Category;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PackingItemDTO {
    private String itemName;
    private Category category;
    private Integer recommendedQuantity;
    private Integer priority;
    private String notes;
    private Boolean isEssential;
    private Double estimatedWeightKg;
    private Boolean isQuantityAdjustable;
}