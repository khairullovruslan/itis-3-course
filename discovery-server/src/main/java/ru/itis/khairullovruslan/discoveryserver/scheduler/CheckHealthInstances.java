package ru.itis.khairullovruslan.discoveryserver.scheduler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import ru.itis.khairullovruslan.discoveryserver.service.DiscoveryService;

@Service
@Slf4j
@RequiredArgsConstructor
public class CheckHealthInstances {
    private final DiscoveryService discoveryService;

    @Scheduled(cron = "*/10 * * * * *")
    public void checkInstances() {
        log.info("start checking services health");
        discoveryService.checkHealth();
    }
}
