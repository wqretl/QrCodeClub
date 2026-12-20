package org.example.qrcodeclub.service;


import lombok.RequiredArgsConstructor;
import org.example.qrcodeclub.dto.Member.MemberCreateRequest;
import org.example.qrcodeclub.dto.Member.MemberResponse;
import org.example.qrcodeclub.dto.Member.MemberUpdateRequest;
import org.example.qrcodeclub.entity.Member;
import org.example.qrcodeclub.exception.NotFoundException;
import org.example.qrcodeclub.mapper.MemberMapper;
import org.example.qrcodeclub.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;
    private final MemberMapper memberMapper;

    @Transactional
    public MemberResponse createMember(MemberCreateRequest memberCreateRequest) {
        Member member = memberMapper.ToMember(memberCreateRequest);
        memberRepository.save(member);
        return memberMapper.ToMemberResponse(member);
    }


    @Transactional(readOnly = true)
    public MemberResponse getMemberById(Long memberId) {

        MemberResponse memberResponse = memberMapper
                .ToMemberResponse(memberRepository.findById(memberId).orElseThrow(()-> new NotFoundException("member not found")));
        return memberResponse;
    }

    @Transactional(readOnly = true)
    public List<MemberResponse> getAllMembers() {
        List<MemberResponse> members = memberMapper.ToMemberResponsesList(memberRepository.findAll());
        return members;
    }

    @Transactional
    public MemberResponse updateMember( Long memberId,MemberUpdateRequest memberUpdateRequest) {

        Member member = memberRepository.findById(memberId).orElseThrow(()-> new NotFoundException("member not found"));

        memberMapper.updateMember(memberUpdateRequest, member);
        return memberMapper.ToMemberResponse(member);
    }

    @Transactional
    public void deleteMember(Long memberId) {
        memberRepository.deleteById(memberId);

    }



}
