package com.travelpack.controller;

import com.travelpack.domain.entity.PackingRule;
import com.travelpack.repository.PackingRuleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/test")
public class PackingTestController {

    @Autowired
    private PackingRuleRepository packingRuleRepository;

    @GetMapping("/rules")
    public List<PackingRule> getAllRules() {
        return packingRuleRepository.findAll();
    }

    @GetMapping("/rules/activity/{activity}")
    public List<PackingRule> getRulesByActivity(@PathVariable String activity) {
        return packingRuleRepository.findByActivityType(
                com.travelpack.domain.enums.ActivityType.valueOf(activity.toUpperCase())
        );
    }

    @PostMapping("/rules")
    public PackingRule addRule(@RequestBody PackingRule rule) {
        return packingRuleRepository.save(rule);
    }

    @DeleteMapping("/rules/{id}")
    public String deleteRule(@PathVariable Long id) {
        packingRuleRepository.deleteById(id);
        return "Rule deleted successfully";
    }
}