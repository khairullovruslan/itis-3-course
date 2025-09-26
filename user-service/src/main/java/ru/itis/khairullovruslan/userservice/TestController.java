package ru.itis.khairullovruslan.userservice;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.itis.khairullovruslan.discovery.starter.config.DiscoveryClient;

@RestController
@RequestMapping("/check")
@RequiredArgsConstructor
public class TestController {
    private final DiscoveryClient client;


    @GetMapping("/{serviceName}")
    public String check(@PathVariable("serviceName") String serviceName){
        return client.getInstance(serviceName).toString();
    }

}
