package com.example.testtask.service;

import com.example.testtask.domain.member.Member;
import com.example.testtask.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Transactional
    public Member createMember(String name, String email) {
        memberRepository.findByEmail(email).ifPresent(member -> {
            throw new IllegalArgumentException("Email already registered: " + email);
        });
        Member member = new Member(name, email);
        return memberRepository.save(member);
    }

    public Member getMember(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Member not found: " + id));
    }

    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }
}
