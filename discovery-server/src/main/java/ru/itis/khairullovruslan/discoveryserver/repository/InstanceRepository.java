package ru.itis.khairullovruslan.discoveryserver.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.itis.khairullovruslan.discoveryserver.entity.Instance;
import ru.itis.khairullovruslan.discoveryserver.entity.Services;

import java.util.List;
import java.util.Optional;

public interface InstanceRepository extends JpaRepository<Instance, Long> {
}