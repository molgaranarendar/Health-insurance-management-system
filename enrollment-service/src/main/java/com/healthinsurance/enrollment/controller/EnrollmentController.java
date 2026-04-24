package com.healthinsurance.enrollment.controller;

import com.healthinsurance.enrollment.model.Enrollment;
import com.healthinsurance.enrollment.service.EnrollmentService;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    private final EnrollmentService service;

    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    @GetMapping
    public List<Enrollment> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Enrollment getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Enrollment create(@RequestBody Enrollment request) {
        return service.createEnrollment(request);
    }
}
