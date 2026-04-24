package com.healthinsurance.eligibility.dto;

import java.util.List;

public class EligibilityResponse {
    private Long memberId;
    private String memberName;
    private List<PlanDto> eligiblePlans;
    private String decisionMessage;

    public EligibilityResponse() {}

    public EligibilityResponse(Long memberId, String memberName, List<PlanDto> eligiblePlans, String decisionMessage) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.eligiblePlans = eligiblePlans;
        this.decisionMessage = decisionMessage;
    }

    public Long getMemberId() { return memberId; }
    public String getMemberName() { return memberName; }
    public List<PlanDto> getEligiblePlans() { return eligiblePlans; }
    public String getDecisionMessage() { return decisionMessage; }

    public void setMemberId(Long memberId) { this.memberId = memberId; }
    public void setMemberName(String memberName) { this.memberName = memberName; }
    public void setEligiblePlans(List<PlanDto> eligiblePlans) { this.eligiblePlans = eligiblePlans; }
    public void setDecisionMessage(String decisionMessage) { this.decisionMessage = decisionMessage; }
}
