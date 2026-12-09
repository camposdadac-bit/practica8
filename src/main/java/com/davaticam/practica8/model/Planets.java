package com.davaticam.practica8.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "planets")
@Data
@NoArgsConstructor
public class Planets {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 200, name = "name", columnDefinition = "TEXT")
    private String name;

    @Column(name = "nation_period")
    private Integer nationPeriod;

    @Column(name = "orbital_period")
    private Integer orbitralPeriod;

    @Column(name = "diameter")
    private Integer diameter;

    @Column(name = "climate", columnDefinition = "TEXT")
    private String climate;

    @Column(name = "gravity", columnDefinition = "TEXT")
    private String gravity;

    @Column(name = "terrain", columnDefinition = "TEXT")
    private String terrain;

    @Column(name = "surface_water", columnDefinition = "TEXT")
    private String surfaceWater;

    @Column(name = "population")
    private Long population;

    @CreationTimestamp
    @Column(name = "created_date",insertable = false, updatable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdData;

    @UpdateTimestamp
    @Column(name = "updated_date", insertable = false, updatable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime updatedDate;

    @Column(name = "url", columnDefinition = "TEXT")
    private String url;

    @OneToMany(mappedBy = "planets")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Characters> characters = new ArrayList<>();

}
