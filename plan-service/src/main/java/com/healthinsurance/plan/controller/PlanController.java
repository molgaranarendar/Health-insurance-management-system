package com.healthinsurance.plan.controller;

import com.healthinsurance.plan.model.Plan;
import com.healthinsurance.plan.service.PlanService;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/plans")
public class PlanController {

    private final PlanService service;

    public PlanController(PlanService service) {
        this.service = service;
    }

    @GetMapping
    public List<Plan> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Plan getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Plan create(@RequestBody Plan entity) {
        return service.save(entity);
    }
}
