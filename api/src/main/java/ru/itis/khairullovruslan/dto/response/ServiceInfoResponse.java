package ru.itis.khairullovruslan.dto.response;

import lombok.Builder;

@Builder
public record ServiceInfoResponse(
        String host,
        Integer port
) {
}
