package ru.itis.khairullovruslan.discoveryserver.controller.handlers;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ExceptionMessage{
    private String message;
    private String exceptionName;
}
