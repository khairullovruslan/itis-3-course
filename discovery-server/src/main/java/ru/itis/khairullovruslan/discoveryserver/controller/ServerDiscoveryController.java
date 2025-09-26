package ru.itis.khairullovruslan.discoveryserver.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;
import ru.itis.khairullovruslan.api.discovery.ServerDiscoveryApi;
import ru.itis.khairullovruslan.discoveryserver.service.DiscoveryService;
import ru.itis.khairullovruslan.dto.request.ServiceRegisterRequest;
import ru.itis.khairullovruslan.dto.response.ServiceInfoResponse;
import ru.itis.khairullovruslan.dto.response.ServiceRegisterResponse;

@RestController
@RequiredArgsConstructor
public class ServerDiscoveryController implements ServerDiscoveryApi {
    private final DiscoveryService discoveryService;
    @Override
    public ServiceRegisterResponse register(ServiceRegisterRequest serviceRegisterRequest, String host) {
        return discoveryService.register(serviceRegisterRequest, host.split(":")[0]);
    }

    @Override
    public ServiceInfoResponse discover(String serviceName) {
        return discoveryService.discover(serviceName);
    }
}
