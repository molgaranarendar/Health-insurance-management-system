package com.healthinsurance.eligibility.controller;

import com.healthinsurance.eligibility.dto.EligibilityResponse;
import com.healthinsurance.eligibility.service.EligibilityService;
import java.util.Map;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/eligibility")
public class EligibilityController {

    private final EligibilityService service;

    public EligibilityController(EligibilityService service) {
        this.service = service;
    }

    @GetMapping("/member/{memberId}")
    public EligibilityResponse getEligibility(@PathVariable("memberId") Long memberId) {
        return service.checkEligibility(memberId);
    }

    @GetMapping("/member/{memberId}/plan/{planCode}")
    public Map<String, Object> checkPlanEligibility(@PathVariable("memberId") Long memberId, @PathVariable("planCode") String planCode) {
        boolean eligible = service.isPlanEligible(memberId, planCode);
        return Map.of("memberId", memberId, "planCode", planCode, "eligible", eligible);
    }
}
