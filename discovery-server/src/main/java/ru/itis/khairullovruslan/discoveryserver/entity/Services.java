package ru.itis.khairullovruslan.discoveryserver.entity;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Table(name = "services")
public class Services {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "services_seq")
    @SequenceGenerator(name = "services_seq", sequenceName = "services_sequence", allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @OneToMany(mappedBy = "service", cascade = CascadeType.ALL)
    private List<Instance> instances = new ArrayList<>();

    @OneToOne(mappedBy = "service", cascade = CascadeType.ALL, orphanRemoval = true)
    private ServiceCounter serviceCounter;


}