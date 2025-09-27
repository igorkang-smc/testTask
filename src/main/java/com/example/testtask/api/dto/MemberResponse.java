package com.example.testtask.api.dto;

import com.example.testtask.domain.member.Member;

import java.time.LocalDateTime;

public class MemberResponse {

    private final Long id;
    private final String name;
    private final String email;
    private final LocalDateTime createdAt;

    public MemberResponse(Member member) {
        this.id = member.getId();
        this.name = member.getName();
        this.email = member.getEmail();
        this.createdAt = member.getCreatedAt();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
