package org.example.qrcodeclub.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.qrcodeclub.dto.qrCode.QrCodeCreateRequest;
import org.example.qrcodeclub.dto.qrCode.QrCodeResponse;
import org.example.qrcodeclub.dto.qrCode.QrCodeUpdateRequest;
import org.example.qrcodeclub.service.QrCodeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/qrcodes")
public class QrCodeController {

    private final QrCodeService qrCodeService;

    @PostMapping
    public ResponseEntity<QrCodeResponse> createQrCode(
            @Valid @RequestBody QrCodeCreateRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(qrCodeService.createQrCode(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<QrCodeResponse> getQrCodeById(
            @PathVariable Long id) {

        return ResponseEntity.status(HttpStatus.OK)
                .body(qrCodeService.getQrCodeById(id));
    }

    @GetMapping
    public ResponseEntity<List<QrCodeResponse>> getAllQrCodes() {

        return ResponseEntity.status(HttpStatus.OK)
                .body(qrCodeService.getAllQrCodes());
    }

    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<QrCodeResponse>> getQrCodeByMemberId(
            @PathVariable Long memberId) {

        return ResponseEntity.status(HttpStatus.OK)
                .body(qrCodeService.getQrCodeByMemberId(memberId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<QrCodeResponse> updateQrCode(
            @PathVariable Long id,
            @Valid @RequestBody QrCodeUpdateRequest request) {

        return ResponseEntity.status(HttpStatus.OK)
                .body(qrCodeService.updateQrCode(id,request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQrCode(
            @PathVariable Long id) {

        qrCodeService.deleteQrCodeById(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .build();
    }
}