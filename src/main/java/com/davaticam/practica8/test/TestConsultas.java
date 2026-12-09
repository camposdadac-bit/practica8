package com.davaticam.practica8.test;

import com.davaticam.practica8.repository.StarWarsRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class TestConsultas {
    private static final Logger logger = LoggerFactory.getLogger(TestConsultas.class);

    private final StarWarsRepository repository;

    public TestConsultas(StarWarsRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void ejecutar(){
        System.out.println("CONSULTA 1: Personajes, planeta y películas");
        for (Object[] fila : repository.personajesPlanetaPelicula()) {
            System.out.println("Personaje: " + fila[0] + " | Planeta: " + fila[1] + " | Película: " + fila[2]);
        }
        System.out.println();
        System.out.println();

        System.out.println("CONSULTA 2: Personajes por afiliación y película");
        for (Object[] fila : repository.personajesPorAffiliacionYPelicula()) {
            System.out.println("Afiliación: " + fila[0] + " | Película: " + fila[1] + " | Personajes distintos: " + fila[2]);
        }

        System.out.println();
        System.out.println();

        System.out.println("CONSULTA 3: Muertes, asesinos, planetas y película");
        for (Object[] fila : repository.personajesMuereMataPlanetaPelicula()) {
            System.out.println(
                    "Muere: " + fila[0] + " (" + fila[1] + ") | " +
                            "Mata: " + fila[2] + " (" + fila[3] + ") | " +
                            "Película: " + fila[4]
            );
        }

        System.out.println();
        System.out.println();

        System.out.println("CONSULTA 4: Personajes y películas por planeta");
        for(Object[] fila: repository.personajesPorPlanetaYNumeroPeliculas()){
            System.out.println(
                    "Planeta: " + fila[0] + " | " +
                    "Personjes: " + fila[1] + " | " +
                    "Películas distintas: " + fila[2]
                    );
        }

        System.out.println();
        System.out.println();

        System.out.println("CONSULTA 5: Muertes por película y afiliación del asesino");
        for (Object[] fila : repository.muertesPorPeliculaYAfiliacion()){
            System.out.println(
                    "Película: " + fila[0] + " | " +
                    "Afilación asesino: " + fila[1] + " | " +
                    "Muertes: " + fila[2]
            );
        }
    }
}
