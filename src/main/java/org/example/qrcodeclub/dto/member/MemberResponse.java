package org.example.qrcodeclub.dto.member;

import java.time.Instant;

public record MemberResponse
        (
            Long id ,
            String firstName,
            String lastName,
            String patronymic,
            Instant createdAt
        )
{

}
