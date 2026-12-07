package com.davaticam.practica8.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "films")
@Data
@NoArgsConstructor
public class Films {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 12)
    private String espisode;

    @Column(length = 30)
    private String title;

    @ManyToMany(mappedBy = "film")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Characters> charactersSet = new HashSet<>();
}
