package ru.itis.khairullovruslan.discovery.starter.config;


import lombok.RequiredArgsConstructor;
import org.springframework.web.reactive.function.client.WebClient;
import ru.itis.khairullovruslan.discovery.starter.config.property.DiscoveryProperties;
import ru.itis.khairullovruslan.dto.response.ServiceInfoResponse;

import java.net.URI;
import java.net.URISyntaxException;

@RequiredArgsConstructor
public class DiscoveryClient {
    private final WebClient webClient;
    private final DiscoveryProperties discoveryProperties;

    public URI getInstance(String serviceName) {
        String url = "http://%s:%s/api/v1/discovery/discover/%s".formatted(
                discoveryProperties.getServer().getHost(),
                discoveryProperties.getServer().getPort(),
                serviceName);
        ServiceInfoResponse response = webClient
                .get()
                .uri(url)
                .retrieve()
                .bodyToMono(ServiceInfoResponse.class)
                .block();

        if (response == null) {
            throw new RuntimeException("empty result for %s".formatted(serviceName));
        }

        try {
            return new URI("http", null, response.host(), response.port(), null, null, null);
        } catch (URISyntaxException e) {
            throw new RuntimeException("invalid URI", e);
        }
    }

}
