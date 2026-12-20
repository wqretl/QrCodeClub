package org.example.qrcodeclub.mapper;

import org.example.qrcodeclub.dto.QrCode.QrCodeResponse;
import org.example.qrcodeclub.entity.QrCode;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper (componentModel = "spring")
public interface QrCodeMapper {

    @Mapping(source = "member.id", target = "memberId")
    QrCodeResponse toQrCodeResponse (QrCode qrCode);

    List<QrCodeResponse> toQrCodeResponseList(List<QrCode> qrCodes);


}
