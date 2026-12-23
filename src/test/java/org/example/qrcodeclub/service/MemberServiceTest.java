package org.example.qrcodeclub.service;

import org.example.qrcodeclub.dto.member.MemberCreateRequest;
import org.example.qrcodeclub.dto.member.MemberResponse;
import org.example.qrcodeclub.entity.Member;
import org.example.qrcodeclub.mapper.MemberMapper;
import org.example.qrcodeclub.repository.MemberRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class MemberServiceTest {

    @Mock
    private MemberRepository memberRepository;

    @Mock
    MemberMapper memberMapper;

    @InjectMocks
    private MemberService memberService;



    @Test
    void shouldCreateMember() {
        MemberCreateRequest memberCreateRequest = new MemberCreateRequest("Danila","Storozhev","Valerievich");

        Member member = new Member();
        member.setFirstName("Danila");
        member.setLastName("Storozhev");
        member.setPatronymic("Valerievich");

        MemberResponse memberExpectedResponse = new MemberResponse(1L,
                "Danila",
                "Storozhev",
                "Valerievich"
        , Instant.now());

        when(memberMapper.ToMember(memberCreateRequest)).thenReturn(member);
        when(memberMapper.ToMemberResponse(member)).thenReturn(memberExpectedResponse);


        MemberResponse actualResponse = memberService.createMember(memberCreateRequest);

        verify(memberRepository).save(member);

        Assertions.assertEquals(memberExpectedResponse, actualResponse);

    }

}
