package com.davaticam.practica8.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigInteger;
import java.time.LocalDate;

@Entity
@Table(name = "planets")
@Data
@NoArgsConstructor
public class Planets {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 200)
    private String name;

    @Column(name = "nation_period", nullable = false)
    private int nationPeriod;

    @Column(name = "orbital_period", nullable = false)
    private int orbitralPeriod;

    @Column(name = "diameter", nullable = false)
    private int diameter;

    @Column(name = "cliamete", nullable = false)
    private String cliamete;

    @Column(name = "gravity", nullable = false)
    private String terrain;

    @Column(name = "surface_water", nullable = false)
    private String surfaceWater;

    @Column(name = "population", nullable = false)
    private BigInteger population;

    @UpdateTimestamp
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private LocalDate createdData;
}
