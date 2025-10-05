package ru.itis.khairullovruslan.discoveryserver.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.itis.khairullovruslan.discoveryserver.entity.ServiceCounter;
import ru.itis.khairullovruslan.discoveryserver.entity.Services;

import java.util.Optional;

public interface ServiceCounterRepository extends JpaRepository<ServiceCounter, Long> {
}
