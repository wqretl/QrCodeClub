package org.example.qrcodeclub.dto.qrCode;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record QrCodeCreateRequest
        (
            @NotNull
            @Min(1)
            Long memberId
        )
{
}
