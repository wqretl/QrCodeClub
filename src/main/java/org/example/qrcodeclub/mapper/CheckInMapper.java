package org.example.qrcodeclub.mapper;


import org.example.qrcodeclub.dto.checkin.CheckInResponse;
import org.example.qrcodeclub.entity.Member;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CheckInMapper {

    CheckInResponse toCheckInResponse(Member member);

}
