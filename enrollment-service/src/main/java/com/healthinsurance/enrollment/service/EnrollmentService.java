package com.healthinsurance.enrollment.service;

import com.healthinsurance.enrollment.client.EligibilityClient;
import com.healthinsurance.enrollment.client.MemberClient;
import com.healthinsurance.enrollment.model.Enrollment;
import com.healthinsurance.enrollment.repository.EnrollmentRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class EnrollmentService {

    private final EnrollmentRepository repository;
    private final EligibilityClient eligibilityClient;
    private final MemberClient memberClient;

    public EnrollmentService(EnrollmentRepository repository, EligibilityClient eligibilityClient, MemberClient memberClient) {
        this.repository = repository;
        this.eligibilityClient = eligibilityClient;
        this.memberClient = memberClient;
    }

    public List<Enrollment> findAll() {
        return repository.findAll();
    }

    public Enrollment findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Enrollment not found with id: " + id));
    }

    public Enrollment createEnrollment(Enrollment request) {
        Map<String, Object> eligibility = eligibilityClient.checkPlanEligibility(request.getMemberId(), request.getPlanCode());
        Object eligible = eligibility.get("eligible");
        if (!(eligible instanceof Boolean) || !((Boolean) eligible)) {
            throw new RuntimeException("Member is not eligible for selected plan");
        }

        Map<String, Object> member = memberClient.getMember(request.getMemberId());
        request.setMemberName(String.valueOf(member.get("fullName")));
        request.setEnrollmentStatus("ACTIVE");
        request.setEnrollmentDate(LocalDate.now());

        return repository.save(request);
    }
}
