package ru.itis.khairullovruslan.discoveryserver.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "instances")
public class Instance {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "instances_seq")
    @SequenceGenerator(name = "instances_seq", sequenceName = "instances_sequence", allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "host", nullable = false)
    private String host;

    @Column(name = "port", nullable = false)
    private Integer port;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "service_id", nullable = false)
    private Services service;


}