package org.example.qrcodeclub.dto.QrCode;

import java.time.Instant;
import java.util.UUID;

public record QrCodeResponse
        (
                Long id ,
                UUID uuid,
                Long memberId,
                Instant createdAt,
                Instant updatedAt
        )
{
}
