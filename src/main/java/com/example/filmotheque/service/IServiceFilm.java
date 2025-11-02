package com.example.filmotheque.service;

import com.example.filmotheque.entity.Film;

import java.util.List;
import java.util.Optional;

public interface IServiceFilm {
    List<Film> getAllFilms();
    Optional<Film> getFilmById(Long id);
    Film saveFilm(Film film);
    void deleteFilm(Long id);
    List<Film> getFilmsByCategorie(Long categorieId);
}

