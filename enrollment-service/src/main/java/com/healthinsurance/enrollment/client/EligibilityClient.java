package com.healthinsurance.enrollment.client;

import java.util.Map;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "eligibility-service")
public interface EligibilityClient {
    @GetMapping("/api/eligibility/member/{memberId}/plan/{planCode}")
    Map<String, Object> checkPlanEligibility(@PathVariable("memberId") Long memberId, @PathVariable("planCode") String planCode);
}
