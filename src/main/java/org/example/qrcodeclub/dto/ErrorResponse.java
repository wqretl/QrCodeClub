package org.example.qrcodeclub.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record ErrorResponse
        (
                String message,
                int code,
                @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime timestamp
        )
{
}
