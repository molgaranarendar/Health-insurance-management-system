package com.healthinsurance.eligibility.service;

import com.healthinsurance.eligibility.client.MemberClient;
import com.healthinsurance.eligibility.client.PlanClient;
import com.healthinsurance.eligibility.dto.EligibilityResponse;
import com.healthinsurance.eligibility.dto.MemberDto;
import com.healthinsurance.eligibility.dto.PlanDto;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class EligibilityService {

    private final MemberClient memberClient;
    private final PlanClient planClient;

    public EligibilityService(MemberClient memberClient, PlanClient planClient) {
        this.memberClient = memberClient;
        this.planClient = planClient;
    }

    public EligibilityResponse checkEligibility(Long memberId) {
        MemberDto member = memberClient.getMemberById(memberId);
        List<PlanDto> eligiblePlans = planClient.getPlans().stream()
                .filter(plan -> member.getAge() >= plan.getMinimumEligibleAge())
                .filter(plan -> member.getAnnualIncome() <= plan.getMaximumEligibleIncome())
                .collect(Collectors.toList());

        String message = eligiblePlans.isEmpty()
                ? "No eligible plans found for this member"
                : "Member is eligible for " + eligiblePlans.size() + " plan(s)";

        return new EligibilityResponse(member.getId(), member.getFullName(), eligiblePlans, message);
    }

    public boolean isPlanEligible(Long memberId, String planCode) {
        return checkEligibility(memberId).getEligiblePlans().stream()
                .anyMatch(plan -> plan.getPlanCode().equalsIgnoreCase(planCode));
    }
}
