package com.example.testtask;

import com.example.testtask.domain.member.Member;
import com.example.testtask.service.MemberService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@Transactional
class MemberServiceTest {

    @Autowired
    private MemberService memberService;

    @Test
    void createMemberRegistersNewMember() {
        Member member = memberService.createMember("Alice", "alice@example.com");

        assertThat(member.getId()).isNotNull();
        assertThat(memberService.getMember(member.getId()).getEmail()).isEqualTo("alice@example.com");
    }

    @Test
    void duplicateEmailThrowsException() {
        memberService.createMember("Alice", "alice@example.com");

        assertThatThrownBy(() -> memberService.createMember("Bob", "alice@example.com"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Email already registered");
    }
}
