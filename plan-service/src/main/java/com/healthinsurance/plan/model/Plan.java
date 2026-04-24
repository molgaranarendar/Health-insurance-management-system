package com.healthinsurance.plan.model;

import jakarta.persistence.*;


@Entity
@Table(name = "plans")
public class Plan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String planCode;
    private String planName;
    private Double premiumAmount;
    private Integer minimumEligibleAge;
    private Double maximumEligibleIncome;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPlanCode() { return planCode; }
    public void setPlanCode(String planCode) { this.planCode = planCode; }
    public String getPlanName() { return planName; }
    public void setPlanName(String planName) { this.planName = planName; }
    public Double getPremiumAmount() { return premiumAmount; }
    public void setPremiumAmount(Double premiumAmount) { this.premiumAmount = premiumAmount; }
    public Integer getMinimumEligibleAge() { return minimumEligibleAge; }
    public void setMinimumEligibleAge(Integer minimumEligibleAge) { this.minimumEligibleAge = minimumEligibleAge; }
    public Double getMaximumEligibleIncome() { return maximumEligibleIncome; }
    public void setMaximumEligibleIncome(Double maximumEligibleIncome) { this.maximumEligibleIncome = maximumEligibleIncome; }
}
