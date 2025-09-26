package ru.itis.khairullovruslan.api.discovery;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.itis.khairullovruslan.dto.request.ServiceRegisterRequest;
import ru.itis.khairullovruslan.dto.response.ServiceInfoResponse;
import ru.itis.khairullovruslan.dto.response.ServiceRegisterResponse;

@RequestMapping("/api/v1/discovery")
public interface ServerDiscoveryApi {

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    ServiceRegisterResponse register(@RequestBody ServiceRegisterRequest serviceRegisterRequest,
                                     @RequestHeader("Host") String host);

    @GetMapping("/discover/{serviceName}")
    @ResponseStatus(HttpStatus.OK)
    ServiceInfoResponse discover(@PathVariable("serviceName") String serviceName);
}
