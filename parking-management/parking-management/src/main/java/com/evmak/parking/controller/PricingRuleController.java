package com.evmak.parking.controller;

import com.evmak.parking.entity.PricingRule;
import com.evmak.parking.repository.PricingRuleRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pricing-rules")
public class PricingRuleController {

    private final PricingRuleRepository pricingRuleRepository;

    public PricingRuleController(PricingRuleRepository pricingRuleRepository) {
        this.pricingRuleRepository = pricingRuleRepository;
    }

    // CREATE
    @PostMapping
    public PricingRule createPricingRule(@RequestBody PricingRule rule) {
        return pricingRuleRepository.save(rule);
    }

    // READ ALL
    @GetMapping
    public List<PricingRule> getAllPricingRules() {
        return pricingRuleRepository.findAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public PricingRule getPricingRuleById(@PathVariable Long id) {
        return pricingRuleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pricing Rule not found"));
    }

    // UPDATE
    @PutMapping("/{id}")
    public PricingRule updatePricingRule(@PathVariable Long id, @RequestBody PricingRule updatedRule) {
        return pricingRuleRepository.findById(id)
                .map(rule -> {
                    rule.setFacility(updatedRule.getFacility());
                    rule.setRuleType(updatedRule.getRuleType());
                    rule.setConditionText(updatedRule.getConditionText());
                    rule.setMultiplier(updatedRule.getMultiplier());
                    rule.setActive(updatedRule.getActive());
                    return pricingRuleRepository.save(rule);
                })
                .orElseThrow(() -> new RuntimeException("Pricing Rule not found"));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deletePricingRule(@PathVariable Long id) {
        if (!pricingRuleRepository.existsById(id)) {
            throw new RuntimeException("Pricing Rule not found");
        }
        pricingRuleRepository.deleteById(id);
        return "Pricing Rule deleted successfully";
    }
}
