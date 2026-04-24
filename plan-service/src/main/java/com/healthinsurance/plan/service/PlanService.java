package com.healthinsurance.plan.service;

import com.healthinsurance.plan.model.Plan;
import com.healthinsurance.plan.repository.PlanRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PlanService {

    private final PlanRepository repository;

    public PlanService(PlanRepository repository) {
        this.repository = repository;
    }

    public List<Plan> findAll() {
        return repository.findAll();
    }

    public Plan findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Plan not found with id: " + id));
    }

    public Plan save(Plan entity) {
        return repository.save(entity);
    }
}
