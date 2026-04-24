package com.healthinsurance.claims.controller;

import com.healthinsurance.claims.model.Claim;
import com.healthinsurance.claims.service.ClaimService;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/claims")
public class ClaimController {

    private final ClaimService service;

    public ClaimController(ClaimService service) {
        this.service = service;
    }

    @GetMapping
    public List<Claim> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Claim getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Claim create(@RequestBody Claim claim) {
        return service.save(claim);
    }
}
