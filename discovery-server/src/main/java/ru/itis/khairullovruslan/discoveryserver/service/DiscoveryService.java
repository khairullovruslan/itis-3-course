package ru.itis.khairullovruslan.discoveryserver.service;

import ru.itis.khairullovruslan.dto.request.ServiceRegisterRequest;
import ru.itis.khairullovruslan.dto.response.ServiceInfoResponse;
import ru.itis.khairullovruslan.dto.response.ServiceRegisterResponse;

public interface DiscoveryService {

    ServiceRegisterResponse register(ServiceRegisterRequest serviceRegisterRequest, String host);

    ServiceInfoResponse discover(String serviceName);

    void checkHealth();
}
