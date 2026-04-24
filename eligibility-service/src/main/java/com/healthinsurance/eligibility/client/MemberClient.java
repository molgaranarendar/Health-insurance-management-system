package com.healthinsurance.eligibility.client;

import com.healthinsurance.eligibility.dto.MemberDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "member-service")
public interface MemberClient {
    @GetMapping("/api/members/{id}")
    MemberDto getMemberById(@PathVariable("id") Long id);
}
