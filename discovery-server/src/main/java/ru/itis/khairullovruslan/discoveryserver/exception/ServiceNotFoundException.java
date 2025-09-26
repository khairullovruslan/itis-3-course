package ru.itis.khairullovruslan.discoveryserver.exception;

public class ServiceNotFoundException extends NotFoundServiceException {

    public ServiceNotFoundException(String message) {
        super("service - %s not found".formatted(message));
    }
}
