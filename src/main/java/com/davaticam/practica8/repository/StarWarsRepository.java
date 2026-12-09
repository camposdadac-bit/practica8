package com.davaticam.practica8.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StarWarsRepository {
    @PersistenceContext
    private EntityManager entityManager;

    public List<Object[]> personajesPlanetaPelicula(){
        return entityManager.createQuery("""
                SELECT c.name, p.name, f.title
                FROM Characters c
                LEFT JOIN c.planets p
                LEFT JOIN c.films f
                ORDER BY c.name, f.title
                """, Object[].class).getResultList();
    }

    public List<Object[]> personajesPorAffiliacionYPelicula(){
        return entityManager.createQuery("""
                SELECT a.affiliation, f.title, COUNT(DISTINCT c) 
                FROM Characters c
                JOIN c.affiliation a
                JOIN c.films f
                GROUP BY a.affiliation, f.title
                ORDER BY f.title, a.affiliation
                """, Object[].class).getResultList();
    }

    public List<Object[]> personajesMuereMataPlanetaPelicula(){
        return entityManager.createQuery("""
                SELECT c.name, pv.name, k.name, pk.name, f.title
                FROM Deaths d
                JOIN d.character c
                LEFT JOIN c.planets pv
                LEFT JOIN d.killer k
                LEFT JOIN k.planets pk
                JOIN d.film f
                ORDER BY f.title, c.name
                """, Object[].class).getResultList();
    }

    public List<Object[]> personajesPorPlanetaYNumeroPeliculas(){
        return entityManager.createQuery("""
               SELECT p.name, COUNT(DISTINCT c), COUNT(DISTINCT f)
               FROM Planets p
               LEFT JOIN p.characters c
               LEFT JOIN c.films f
               GROUP BY p.id, p.name
               ORDER BY p.name
               """, Object[].class).getResultList();
    }

    public List<Object[]> muertesPorPeliculaYAfiliacion(){
        return entityManager.createQuery("""
                SELECT f.title, a.affiliation, COUNT(DISTINCT d)
                FROM Deaths d
                JOIN d.film f
                LEFT JOIN d.killer k
                LEFT JOIN k.affiliation a
                GROUP BY f.title, a.affiliation
                ORDER BY f.title, a.affiliation
                """, Object[].class).getResultList();
    }
}
