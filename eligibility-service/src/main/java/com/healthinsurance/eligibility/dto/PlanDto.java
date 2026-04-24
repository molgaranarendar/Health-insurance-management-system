package com.healthinsurance.eligibility.dto;

public class PlanDto {
    private Long id;
    private String planCode;
    private String planName;
    private Double premiumAmount;
    private Integer minimumEligibleAge;
    private Double maximumEligibleIncome;

    public Long getId() { return id; }
    public String getPlanCode() { return planCode; }
    public String getPlanName() { return planName; }
    public Double getPremiumAmount() { return premiumAmount; }
    public Integer getMinimumEligibleAge() { return minimumEligibleAge; }
    public Double getMaximumEligibleIncome() { return maximumEligibleIncome; }

    public void setId(Long id) { this.id = id; }
    public void setPlanCode(String planCode) { this.planCode = planCode; }
    public void setPlanName(String planName) { this.planName = planName; }
    public void setPremiumAmount(Double premiumAmount) { this.premiumAmount = premiumAmount; }
    public void setMinimumEligibleAge(Integer minimumEligibleAge) { this.minimumEligibleAge = minimumEligibleAge; }
    public void setMaximumEligibleIncome(Double maximumEligibleIncome) { this.maximumEligibleIncome = maximumEligibleIncome; }
}
