package ru.itis.khairullovruslan.discovery.starter.config;


import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import ru.itis.khairullovruslan.discovery.starter.config.property.DiscoveryProperties;

@Configuration
@RequiredArgsConstructor
@ConditionalOnProperty(prefix = "discovery", value = "enabled", havingValue = "true")
public class DiscoveryConfig {
    @Bean
    DiscoveryProperties discoveryProperties(){
        return new DiscoveryProperties();
    }
    @Bean
    WebClient webClient(){
        return WebClient.builder().build();
    }
    @Bean
    public DiscoveryClient discoveryClient(WebClient webClient, DiscoveryProperties props) {
        return new DiscoveryClient(webClient, props);
    }
    @Bean
    public RegistrationListener registrationListener(WebClient webClient, DiscoveryProperties props) {
        return new RegistrationListener(props, webClient);
    }
}
