package com.ms.user.dtos;

import java.util.UUID;

public record UserResponseDto(
        UUID id,
        String email,
        String name
) {
}
