package com.example.testtask.api;

import com.example.testtask.api.dto.MemberRequest;
import com.example.testtask.api.dto.MemberResponse;
import com.example.testtask.domain.member.Member;
import com.example.testtask.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MemberResponse createMember(@Valid @RequestBody MemberRequest request) {
        Member member = memberService.createMember(request.getName(), request.getEmail());
        return new MemberResponse(member);
    }

    @GetMapping("/{id}")
    public MemberResponse getMember(@PathVariable Long id) {
        return new MemberResponse(memberService.getMember(id));
    }

    @GetMapping
    public List<MemberResponse> getMembers() {
        return memberService.getAllMembers().stream()
                .map(MemberResponse::new)
                .toList();
    }
}
