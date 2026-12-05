/**
 * Copyright (c) 2026 Melany Castillo Guzman. Todos los derechos reservados.
 * Proyecto Final INF514 - Programacion II Java (UASD).
 */
package com.sakila.controllers;

import com.sakila.data.FilmData;
import com.sakila.models.Film;
import com.sakila.models.Language;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


public class FilmController {

    private final FilmData filmData;
    private final List<Film> cachePeliculas;

 
    public FilmController() {
        this.filmData = new FilmData();
        this.cachePeliculas = new ArrayList<>();
    }

 
    public List<Film> cargarTodas() throws SQLException {
        cachePeliculas.clear();
        cachePeliculas.addAll(filmData.get());
        return new ArrayList<>(cachePeliculas);
    }

 
    public List<Film> obtenerListaEnMemoria() {
        return new ArrayList<>(cachePeliculas);
    }


    public Film crearPelicula(String title, String description, Integer releaseYear, int languageId)
            throws SQLException {
        Language language = new Language();
        language.setLanguageId(languageId);

        Film film = new Film();
        film.setTitle(title != null ? title.trim().toUpperCase() : "");
        film.setDescription(description);
        film.setReleaseYear(releaseYear);
        film.setLanguage(language);
        film.setActive(true);

        Film creada = filmData.post(film);
        cargarTodas();
        return creada;
    }


    public Optional<Film> buscarPorId(int id) throws SQLException {
        return filmData.get(id);
    }


    public List<Film> buscarPorTitulo(String tituloParcial) {
        String filtro = tituloParcial != null ? tituloParcial.trim().toLowerCase() : "";
        return cachePeliculas.stream()
                .filter(f -> f.getTitle() != null && f.getTitle().toLowerCase().contains(filtro))
                .collect(Collectors.toList());
    }


    public boolean actualizarPelicula(Film film) throws SQLException {
        boolean actualizada = filmData.put(film);
        if (actualizada) {
            cargarTodas();
        }
        return actualizada;
    }

  
    public boolean eliminarLogico(int id) throws SQLException {
        boolean eliminada = filmData.delete(id);
        if (eliminada) {
            cachePeliculas.removeIf(f -> f.getFilmId() == id);
        }
        return eliminada;
    }
}