package org.example.qrcodeclub.dto.qrCode;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record QrCodeUpdateRequest(
        @NotNull UUID uuid
        ) {
}
