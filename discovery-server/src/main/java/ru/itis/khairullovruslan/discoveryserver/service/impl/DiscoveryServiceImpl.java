package ru.itis.khairullovruslan.discoveryserver.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;
import ru.itis.khairullovruslan.discoveryserver.entity.Instance;
import ru.itis.khairullovruslan.discoveryserver.entity.ServiceCounter;
import ru.itis.khairullovruslan.discoveryserver.entity.Services;
import ru.itis.khairullovruslan.discoveryserver.exception.ServiceNotFoundException;
import ru.itis.khairullovruslan.discoveryserver.repository.InstanceRepository;
import ru.itis.khairullovruslan.discoveryserver.repository.ServiceCounterRepository;
import ru.itis.khairullovruslan.discoveryserver.repository.ServicesRepository;
import ru.itis.khairullovruslan.discoveryserver.service.DiscoveryService;
import ru.itis.khairullovruslan.dto.request.ServiceRegisterRequest;
import ru.itis.khairullovruslan.dto.response.ServiceInfoResponse;
import ru.itis.khairullovruslan.dto.response.ServiceRegisterResponse;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class DiscoveryServiceImpl implements DiscoveryService {
    private final WebClient webClient;
    private final ServicesRepository servicesRepository;
    private final ServiceCounterRepository serviceCounterRepository;
    private final InstanceRepository instanceRepository;

    @Override
    @Transactional
    public ServiceRegisterResponse register(ServiceRegisterRequest request, String host) {
        Optional<Services> optionalService = servicesRepository.findByNameWithInstances(request.serviceName());

        Services service;
        if (optionalService.isEmpty()) {
            service = new Services();
            service.setName(request.serviceName());

            ServiceCounter serviceCounter = new ServiceCounter();
            service.setServiceCounter(serviceCounter);
            serviceCounter.setService(service);

        } else {
            service = optionalService.get();
        }

        Instance instance = new Instance();
        instance.setHost(host);
        instance.setPort(request.port());
        instance.setService(service);
        service.getInstances().add(instance);

        servicesRepository.save(service);
        return ServiceRegisterResponse
                .builder()
                .status("registered")
                .build();


    }

    @Override
    @Transactional(isolation = Isolation.REPEATABLE_READ)
    public ServiceInfoResponse discover(String serviceName) {
        Optional<Services> optionalService = servicesRepository.findByNameWithInstances(serviceName);

        if (optionalService.isEmpty()) {
            throw new ServiceNotFoundException(serviceName);
        }

        Services service = optionalService.get();
        List<Instance> instances = service.getInstances();
        if (instances.isEmpty()) {
            throw new ServiceNotFoundException(serviceName);
        }

        ServiceCounter serviceCounter = service.getServiceCounter();
        int currentIndex = serviceCounter.getCurrentIndex();

        if (currentIndex >= instances.size()) {
            currentIndex = 0;
        }

        Instance instance = instances.get(currentIndex);
        int nextIndex = (currentIndex + 1) % instances.size();

        serviceCounter.setCurrentIndex(nextIndex);
        serviceCounterRepository.save(serviceCounter);

        return ServiceInfoResponse.builder()
                .host(instance.getHost())
                .port(instance.getPort())
                .build();

    }

    @Override
    public void checkHealth() {
        List<Services> services = servicesRepository.findAllWithInstances();
        for (Services service : services) {
            List<Instance> instances = service.getInstances();
            List<Instance> instancesToRemove = new ArrayList<>();


            for (Instance instance : instances) {
                if (!isInstanceHealthy("%s:%s".formatted(instance.getHost(), instance.getPort()))) {
                    log.warn("removing unhealthy instance - {}:{}", instance.getHost(), instance.getPort());
                    instancesToRemove.add(instance);

                }
            }
            if (!instancesToRemove.isEmpty()) {
                instanceRepository.deleteAll(instancesToRemove);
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
