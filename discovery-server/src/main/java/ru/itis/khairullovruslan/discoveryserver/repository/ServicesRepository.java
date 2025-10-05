package ru.itis.khairullovruslan.discoveryserver.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.itis.khairullovruslan.discoveryserver.entity.Services;

import java.util.List;
import java.util.Optional;

public interface ServicesRepository extends JpaRepository<Services, Long> {

    @Query("""
            select s from Services s join fetch s.instances join fetch s.serviceCounter""")
    List<Services> findAllWithInstances();

    @Query("""
            select s from Services s join fetch s.instances join fetch s.serviceCounter where s.name = :name""")
    Optional<Services> findByNameWithInstances(@Param("name") String name);
}
