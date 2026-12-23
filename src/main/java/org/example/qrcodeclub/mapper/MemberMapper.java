package org.example.qrcodeclub.mapper;

import org.example.qrcodeclub.dto.member.MemberCreateRequest;
import org.example.qrcodeclub.dto.member.MemberResponse;
import org.example.qrcodeclub.dto.member.MemberUpdateRequest;
import org.example.qrcodeclub.entity.Member;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper (componentModel = "spring")
public interface MemberMapper {

    MemberResponse ToMemberResponse( Member member) ;

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "qrCodes", ignore = true)
    Member ToMember( MemberCreateRequest memberCreateRequest ) ;

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "qrCodes", ignore = true)
    void updateMember ( MemberUpdateRequest memberUpdateRequest ,
                        @MappingTarget Member member) ;


    List<MemberResponse> ToMemberResponsesList(List<Member> members ) ;
}
