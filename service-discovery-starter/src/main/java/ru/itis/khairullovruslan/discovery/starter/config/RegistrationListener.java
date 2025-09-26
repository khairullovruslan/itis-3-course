package ru.itis.khairullovruslan.discovery.starter.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import ru.itis.khairullovruslan.discovery.starter.config.property.DiscoveryProperties;
import ru.itis.khairullovruslan.dto.request.ServiceRegisterRequest;

@Component
@RequiredArgsConstructor
public class RegistrationListener {

    private final DiscoveryProperties discoveryProperties;
    private final WebClient webClient;

    @EventListener(ApplicationReadyEvent.class)
    public void register() {

        String registerUrl = "http://%s:%s/api/v1/discovery/register".formatted(
                discoveryProperties.getServer().getHost(),
                discoveryProperties.getServer().getPort());
        ServiceRegisterRequest request = ServiceRegisterRequest
                .builder()
                    .port(discoveryProperties.getService().getPort())
                    .serviceName(discoveryProperties.getService().getName())
                .build();

        webClient
                .post()
                .uri(registerUrl)
                .bodyValue(request)
                .retrieve()
                .toBodilessEntity()
                .block();
    }
}