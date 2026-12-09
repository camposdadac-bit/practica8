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

    @Column(length = 12, name = "episode" )
    private String episode;

    @Column(length = 30, name = "title")
    private String title;

    @ManyToMany(mappedBy = "films")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Characters> characters = new HashSet<>();
}
