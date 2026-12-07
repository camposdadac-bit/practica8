package com.davaticam.practica8.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "characters")
@Data
@NoArgsConstructor
public class Characters {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "TEXT", name = "name")
    private String name;

    @Column(name = "height")
    private Integer height;

    @Column(name = "mass")
    private Float mass;

    @Column(columnDefinition = "TEXT", name = "hair_color")
    private String hairColor;

    @Column(columnDefinition = "TEXT", name = "skin_color")
    private String skinColor;

    @Column(columnDefinition = "TEXT", name = "eye_color")
    private String eyeColor;

    @Column(columnDefinition = "TEXT", name = "birth_year")
    private String birthYear;

    @Column(columnDefinition = "TEXT", name = "gender")
    private String gender;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "planet_id", nullable = false)
    private Planets planet;

    @CreationTimestamp
    @Column(name = "created_date")
    private LocalDateTime createdData;

    @UpdateTimestamp
    @Column(name = "updated_date")
    private LocalDateTime updatedDate;

    @Column(name = "url", columnDefinition = "TEXT")
    private String url;

    @ManyToMany
    @JoinTable(
            name = "charcater_film",
            joinColumns = @JoinColumn(name = "id_character"),
            inverseJoinColumns = @JoinColumn(name = "id_film")
    )
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Films> filmsSet = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "charcater_affiliations",
            joinColumns = @JoinColumn(name = "id_character"),
            inverseJoinColumns = @JoinColumn(name = "id_affiliation")
    )
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Affiliations> affiliationsSet = new HashSet<>();
}
