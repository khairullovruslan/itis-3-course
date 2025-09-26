package ru.itis.khairullovruslan.dto.response;

import lombok.Builder;

@Builder
public record ServiceRegisterResponse(
        String status
) {
}
