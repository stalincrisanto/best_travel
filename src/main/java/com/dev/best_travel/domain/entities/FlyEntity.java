package com.dev.best_travel.domain.entities;

import com.dev.best_travel.util.Airline;
import jakarta.persistence.*;

import java.io.Serializable;
import java.math.BigDecimal;

@Entity(name = "fly")
@Table(name = "fly")
public class FlyEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "origin_lat")
    private Double originLat;

    @Column(name = "origin_lng")
    private Double originLng;

    @Column(name = "destiny_lat")
    private Double destinyLat;

    @Column(name = "destiny_lng")
    private Double destinyLng;

    @Column(name = "origin_name", length = 20)
    private String originName;

    @Column(name = "destiny_name", length = 20)
    private String destinyName;

    @Column
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    @Column
    private Airline airline;
}
