package com.healthinsurance.enrollment.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "enrollments")
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long memberId;
    private String memberName;
    private String planCode;
    private String enrollmentStatus;
    private LocalDate enrollmentDate;

    public Long getId() { return id; }
    public Long getMemberId() { return memberId; }
    public String getMemberName() { return memberName; }
    public String getPlanCode() { return planCode; }
    public String getEnrollmentStatus() { return enrollmentStatus; }
    public LocalDate getEnrollmentDate() { return enrollmentDate; }

    public void setId(Long id) { this.id = id; }
    public void setMemberId(Long memberId) { this.memberId = memberId; }
    public void setMemberName(String memberName) { this.memberName = memberName; }
    public void setPlanCode(String planCode) { this.planCode = planCode; }
    public void setEnrollmentStatus(String enrollmentStatus) { this.enrollmentStatus = enrollmentStatus; }
    public void setEnrollmentDate(LocalDate enrollmentDate) { this.enrollmentDate = enrollmentDate; }
}
