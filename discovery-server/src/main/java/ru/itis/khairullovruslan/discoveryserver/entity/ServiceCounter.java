package ru.itis.khairullovruslan.discoveryserver.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "service_counters")
public class ServiceCounter {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "service_counters_seq")
    @SequenceGenerator(name = "service_counters_seq", sequenceName = "service_counters_sequence", allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "current_index", nullable = false)
    private Integer currentIndex = 0;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "service_id", nullable = false, unique = true)
    private Services service;


}