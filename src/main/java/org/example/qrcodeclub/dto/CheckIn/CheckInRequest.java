package org.example.qrcodeclub.dto.CheckIn;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CheckInRequest
        (
                @NotNull
                UUID uuid
        )
{
}
