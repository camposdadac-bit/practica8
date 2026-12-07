package com.davaticam.practica8.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "deaths")
@Data
@NoArgsConstructor
public class Deaths {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_charcater")
    private Characters character;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_killer")
    private Characters killer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_film")
    private Films films;
}
