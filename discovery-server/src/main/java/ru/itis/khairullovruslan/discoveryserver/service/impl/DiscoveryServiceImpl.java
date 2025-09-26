package ru.itis.khairullovruslan.discoveryserver.service.impl;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import ru.itis.khairullovruslan.discoveryserver.exception.ServiceNotFoundException;
import ru.itis.khairullovruslan.discoveryserver.service.DiscoveryService;
import ru.itis.khairullovruslan.dto.request.ServiceRegisterRequest;
import ru.itis.khairullovruslan.dto.response.ServiceInfoResponse;
import ru.itis.khairullovruslan.dto.response.ServiceRegisterResponse;

import java.time.Duration;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

@Service
@RequiredArgsConstructor
public class DiscoveryServiceImpl implements DiscoveryService {
    private final WebClient webClient;
    private final static ConcurrentHashMap<String, Queue<String>> services = new ConcurrentHashMap<>();
    private static final Logger log = LoggerFactory.getLogger(DiscoveryServiceImpl.class);

    @Override
    public ServiceRegisterResponse register(ServiceRegisterRequest request, String host) {
        String address = "%s:%s".formatted(host, request.port());

        Queue<String> instances = services.computeIfAbsent(request.serviceName(), k -> new ConcurrentLinkedQueue<>());
        synchronized (instances){
            if (!instances.contains(address)) {
                instances.add(address);
                log.info("register : {}", request.serviceName());
            } else {
                log.info("service instance - {} already registered: {}", request.serviceName(), address);
            }
            log.info("now {}", services);
            return ServiceRegisterResponse
                    .builder()
                    .status("registered")
                    .build();
        }

    }

    @Override
    public ServiceInfoResponse discover(String serviceName) {
        if (!services.containsKey(serviceName)) {
            throw new ServiceNotFoundException(serviceName);
        }

        Queue<String> instances = services.get(serviceName);
        synchronized (instances) {
            String service = instances.poll();
            if (service == null) {
                throw new ServiceNotFoundException(serviceName);
            }
            instances.offer(service);
            String[] data = service.split(":");
            log.info("discover : {}", serviceName);
            log.info("now {}", services);
            return ServiceInfoResponse
                    .builder()
                        .host(data[0])
                        .port(Integer.parseInt(data[1]))
                    .build();
        }
    }

    @Override
    public void checkHealth() {
        for (String serviceName : new LinkedList<>(services.keySet())) {
            Queue<String> instances = services.get(serviceName);
            if (instances == null || instances.isEmpty()) continue;

            synchronized (instances) {
                int initialSize = instances.size();
                Queue<String> healthyInstances = new ConcurrentLinkedQueue<>();

                for (int i = 0; i < initialSize; i++) {
                    String instance = instances.poll();
                    if (isInstanceHealthy(instance)) {
                        healthyInstances.offer(instance);
                    } else {
                        log.warn("removing unhealthy instance - {}", instance);
                    }
                }
                services.put(serviceName, healthyInstances);
            }
        }
    }
    private boolean isInstanceHealthy(String address) {
        try {
            String url = "http://%s/actuator/health".formatted(address);
            ResponseEntity<Map> response = webClient
                    .get()
                    .uri(url)
                    .retrieve()
                    .toEntity(Map.class)
                    .block(Duration.ofSeconds(2));

            return response != null && response.getStatusCode().is2xxSuccessful();
        } catch (Exception e) {
            return false;
        }
    }
}
