package com.dev.best_travel.domain.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity(name = "hotel")
@Table(name = "hotel")
public class HotelEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (length = 50)
    private String name;

    @Column (length = 50)
    private String address;

    @Column
    private Integer rating;

    @Column
    private BigDecimal price;
}
