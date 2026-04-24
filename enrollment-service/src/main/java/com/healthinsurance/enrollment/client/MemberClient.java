package com.healthinsurance.enrollment.client;

import java.util.Map;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "member-service")
public interface MemberClient {
    @GetMapping("/api/members/{id}")
    Map<String, Object> getMember(@PathVariable("id") Long id);
}
