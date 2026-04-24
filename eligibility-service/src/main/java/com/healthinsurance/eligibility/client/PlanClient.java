package com.healthinsurance.eligibility.client;

import com.healthinsurance.eligibility.dto.PlanDto;
import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "plan-service")
public interface PlanClient {
    @GetMapping("/api/plans")
    List<PlanDto> getPlans();
}
