package com.healthinsurance.member.controller;

import com.healthinsurance.member.model.Member;
import com.healthinsurance.member.service.MemberService;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberService service;

    public MemberController(MemberService service) {
        this.service = service;
    }

    @GetMapping
    public List<Member> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Member getById(@PathVariable("id") Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Member create(@RequestBody Member entity) {
        return service.save(entity);
    }
}
