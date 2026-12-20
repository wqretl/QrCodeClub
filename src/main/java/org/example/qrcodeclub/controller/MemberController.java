package org.example.qrcodeclub.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.qrcodeclub.dto.Member.MemberCreateRequest;
import org.example.qrcodeclub.dto.Member.MemberResponse;
import org.example.qrcodeclub.dto.Member.MemberUpdateRequest;
import org.example.qrcodeclub.service.MemberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/members")
public class MemberController {

    private final MemberService memberService;

    @PostMapping
    public ResponseEntity<MemberResponse> createMember(
            @Valid @RequestBody MemberCreateRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(memberService.createMember(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MemberResponse> getMemberById(
            @PathVariable Long id) {

        return ResponseEntity.status(HttpStatus.OK)
                .body(memberService.getMemberById(id));
    }

    @GetMapping
    public ResponseEntity<List<MemberResponse>> getAllMembers() {

        return ResponseEntity.status(HttpStatus.OK)
                .body(memberService.getAllMembers());
    }

    @PutMapping("/{id}")
    public ResponseEntity<MemberResponse> updateMember(
            @PathVariable Long id,
            @Valid @RequestBody MemberUpdateRequest request) {

        return ResponseEntity.status(HttpStatus.OK)
                .body(memberService.updateMember(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMember(@PathVariable Long id) {

        memberService.deleteMember(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .build();
    }
}