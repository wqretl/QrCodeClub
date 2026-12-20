package org.example.qrcodeclub.service;

import lombok.RequiredArgsConstructor;
import org.example.qrcodeclub.dto.CheckIn.CheckInRequest;
import org.example.qrcodeclub.dto.CheckIn.CheckInResponse;
import org.example.qrcodeclub.entity.QrCode;
import org.example.qrcodeclub.exception.NotFoundException;
import org.example.qrcodeclub.mapper.CheckInMapper;
import org.example.qrcodeclub.repository.QrCodeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CheckInService {

    private final QrCodeRepository qrCodeRepository;
    private final CheckInMapper checkInMapper;

    @Transactional
    public CheckInResponse checkIn(CheckInRequest checkInRequest) {

        QrCode qrCode = qrCodeRepository.findByUuidForUpdate(checkInRequest.uuid()).orElseThrow(() -> new NotFoundException("qrCode was not found"));

        qrCode.setUuid(UUID.randomUUID());

        return checkInMapper.toCheckInResponse(qrCode.getMember());

    }

}
