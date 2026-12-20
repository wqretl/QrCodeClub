package org.example.qrcodeclub.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.qrcodeclub.dto.QrCode.QrCodeCreateRequest;
import org.example.qrcodeclub.dto.QrCode.QrCodeResponse;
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
            @PathVariable Long id) {

        return ResponseEntity.status(HttpStatus.OK)
                .body(qrCodeService.updateQrCode(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQrCode(
            @PathVariable Long id) {

        qrCodeService.deleteQrCode(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .build();
    }
}