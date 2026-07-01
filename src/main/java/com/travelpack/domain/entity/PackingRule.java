package com.travelpack.domain.entity;

import com.travelpack.domain.enums.ActivityType;
import com.travelpack.domain.enums.Category;
import jakarta.persistence.*;
        import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "packing_rules")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PackingRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String weatherCondition;

    private Double minTemperature;
    private Double maxTemperature;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ActivityType activityType;

    @Column(nullable = false)
    private String itemName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Category category;

    @Column(nullable = false)
    private Integer priority; // 1-5 (1 = essential)

    private String notes;

    private Boolean quantityAdjustable = true;
    private Integer baseQuantity = 1;
}