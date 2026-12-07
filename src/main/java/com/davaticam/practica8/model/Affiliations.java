package com.davaticam.practica8.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "affiliations")
@Data
@NoArgsConstructor
public class Affiliations {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private String affiliation;

    @ManyToMany(mappedBy = "affiliations")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Characters> charactersSet = new HashSet<>();
}
