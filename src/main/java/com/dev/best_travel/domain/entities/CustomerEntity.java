package com.dev.best_travel.domain.entities;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.Set;

@Entity (name = "customer")
@Table (name = "customer")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class CustomerEntity implements Serializable {
    @Id
    private String dni;
    @Column(name = "full_name")
    private String fullName;
    @Column(name = "credit_card")
    private String creditCard;
    @Column(name = "phone_number")
    private String phoneNumber;
    @Column(name = "total_flights")
    private Integer totalFlights;
    @Column(name = "total_lodgings")
    private Integer totalLodgings;
    @Column(name = "total_tours")
    private Integer totalTours;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @OneToMany(
            mappedBy = "customer",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            orphanRemoval = true
    )
    private Set<TicketEntity> tickets;

    @OneToMany(
            mappedBy = "customer",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            orphanRemoval = true
    )
    private Set<ReservationEntity> reservations;

    @OneToMany(
            mappedBy = "customer",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            orphanRemoval = true
    )
    private Set<TourEntity> tours;
}
