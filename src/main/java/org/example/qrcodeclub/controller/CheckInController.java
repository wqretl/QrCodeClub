package org.example.qrcodeclub.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.qrcodeclub.dto.checkIn.CheckInRequest;
import org.example.qrcodeclub.dto.checkIn.CheckInResponse;
import org.example.qrcodeclub.service.CheckInService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/check-in")
public class CheckInController {

    private final CheckInService checkInService;

    @PostMapping
    public ResponseEntity<CheckInResponse> checkIn(
            @Valid @RequestBody CheckInRequest request) {

        return ResponseEntity.status(HttpStatus.OK)
                .body(checkInService.checkIn(request));
    }
}