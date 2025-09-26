package ru.itis.khairullovruslan.discovery.starter.config.property;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "discovery")
public class DiscoveryProperties {

    private Boolean enabled;
    private Server server;
    private Service service;

    @Data
    public static class Service {
        private String name;
        private Integer port;
    }

    @Data
    public static class Server {
        private String host;
        private Integer port;
    }

}
