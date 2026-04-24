package com.healthinsurance.member.service;

import com.healthinsurance.member.model.Member;
import com.healthinsurance.member.repository.MemberRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class MemberService {

    private final MemberRepository repository;

    public MemberService(MemberRepository repository) {
        this.repository = repository;
    }

    public List<Member> findAll() {
        return repository.findAll();
    }

    public Member findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Member not found with id: " + id));
    }

    public Member save(Member entity) {
        return repository.save(entity);
    }
}
