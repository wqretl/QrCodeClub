package org.example.qrcodeclub.service;


import lombok.RequiredArgsConstructor;
import org.example.qrcodeclub.dto.qrCode.QrCodeCreateRequest;
import org.example.qrcodeclub.dto.qrCode.QrCodeResponse;
import org.example.qrcodeclub.dto.qrCode.QrCodeUpdateRequest;
import org.example.qrcodeclub.entity.Member;
import org.example.qrcodeclub.entity.QrCode;
import org.example.qrcodeclub.exception.NotFoundException;
import org.example.qrcodeclub.mapper.QrCodeMapper;
import org.example.qrcodeclub.repository.MemberRepository;
import org.example.qrcodeclub.repository.QrCodeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class QrCodeService {

    private final QrCodeRepository qrCodeRepository;
    private final QrCodeMapper qrCodeMapper;
    private final MemberRepository memberRepository;

    @Transactional
    public QrCodeResponse createQrCode(QrCodeCreateRequest qrCodeCreateRequest) {
        Member member  = memberRepository
                .findById(qrCodeCreateRequest.memberId())
                .orElseThrow(()-> new NotFoundException("member not found"));

        QrCode qrCode = new QrCode();
        qrCode.setMember(member);
        qrCode.setUuid(UUID.randomUUID());

        QrCode savedQr = qrCodeRepository.save(qrCode);
        return qrCodeMapper.toQrCodeResponse(savedQr);
    }

    @Transactional(readOnly = true)
    public QrCodeResponse getQrCodeById(Long id) {

        return  qrCodeMapper.toQrCodeResponse(qrCodeRepository.findById(id).orElseThrow(()-> new NotFoundException("qrCode not found")));

    }

    @Transactional(readOnly = true)
    public List<QrCodeResponse> getAllQrCodes(){
        List<QrCode> qrCodes = qrCodeRepository.findAll();
        List<QrCodeResponse> qrCodeResponses = qrCodeMapper.toQrCodeResponseList(qrCodes);

        return qrCodeResponses;
    }

    @Transactional(readOnly = true)
    public List<QrCodeResponse> getQrCodeByMemberId(Long memberId){
        Member member = memberRepository
                .findById(memberId)
                .orElseThrow(()-> new NotFoundException("member not found"));

        List<QrCode> qrCodes = qrCodeRepository.findAllByMember_Id(memberId);
        return qrCodeMapper.toQrCodeResponseList(qrCodes);

    }


    @Transactional
    public QrCodeResponse updateQrCode(Long id,  QrCodeUpdateRequest qrCodeUpdateRequest) {

        QrCode updatableQr = qrCodeRepository
                .findById(id)
                .orElseThrow(()-> new NotFoundException("qrCode not found"));
        updatableQr.setUuid(qrCodeUpdateRequest.uuid());

        return qrCodeMapper.toQrCodeResponse(updatableQr);
    }

    @Transactional
    public void deleteQrCodeById(Long id) {
        QrCode deletableQr = qrCodeRepository
                .findById(id)
                .orElseThrow(()-> new NotFoundException("qrCode not found"));

        qrCodeRepository.delete(deletableQr);

    }

}
