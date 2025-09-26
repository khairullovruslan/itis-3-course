package ru.itis.khairullovruslan.dto.request;

import lombok.Builder;

@Builder
public record ServiceRegisterRequest(
        String serviceName,
        Integer port
) {
}
