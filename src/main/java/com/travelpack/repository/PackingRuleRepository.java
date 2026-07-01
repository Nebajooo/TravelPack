package com.travelpack.repository;
import com.travelpack.domain.entity.PackingRule;
import com.travelpack.domain.enums.ActivityType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PackingRuleRepository extends JpaRepository<PackingRule, Long> {

    List<PackingRule> findByActivityType(ActivityType activityType);

    List<PackingRule> findByWeatherConditionAndActivityType(
            String weatherCondition,
            ActivityType activityType
    );

    @Query("SELECT p FROM PackingRule p WHERE " +
            "p.activityType = :activityType AND " +
            "(:temperature IS NULL OR p.minTemperature IS NULL OR :temperature >= p.minTemperature) AND " +
            "(:temperature IS NULL OR p.maxTemperature IS NULL OR :temperature <= p.maxTemperature)")
    List<PackingRule> findMatchingRules(
            @Param("activityType") ActivityType activityType,
            @Param("temperature") Double temperature
    );

    List<PackingRule> findByActivityTypeAndWeatherConditionOrderByPriorityAsc(
            ActivityType activityType,
            String weatherCondition
    );
}