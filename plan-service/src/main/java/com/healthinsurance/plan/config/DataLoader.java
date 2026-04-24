package com.healthinsurance.plan.config;

import com.healthinsurance.plan.model.Plan;
import com.healthinsurance.plan.repository.PlanRepository;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner loadPlans(PlanRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.saveAll(List.of(
                        create("MEDICARE", "Senior citizen health coverage", 5000.0, 65, 9999999.0),
                        create("MEDICAID", "Low income medical support", 1500.0, 18, 200000.0),
                        create("CHP", "Child Health Plus for families with children", 1200.0, 0, 300000.0),
                        create("HMO", "Basic managed health coverage", 2000.0, 18, 180000.0)
                ));
            }
        };
    }

    private Plan create(String code, String name, Double premium, Integer minAge, Double maxIncome) {
        Plan plan = new Plan();
        plan.setPlanCode(code);
        plan.setPlanName(name);
        plan.setPremiumAmount(premium);
        plan.setMinimumEligibleAge(minAge);
        plan.setMaximumEligibleIncome(maxIncome);
        return plan;
    }
}
