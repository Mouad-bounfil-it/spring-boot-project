package com.example.filmotheque.service;

import com.example.filmotheque.entity.Film;
import com.example.filmotheque.repository.FilmRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ServiceFilm implements IServiceFilm {
    
    @Autowired
    private FilmRepository filmRepository;
    
    @Override
    public List<Film> getAllFilms() {
        return filmRepository.findAll();
    }
    
    @Override
    public Optional<Film> getFilmById(Long id) {
        return filmRepository.findById(id);
    }
    
    @Override
    public Film saveFilm(Film film) {
        return filmRepository.save(film);
    }
    
    @Override
    public void deleteFilm(Long id) {
        filmRepository.deleteById(id);
    }
    
    @Override
    public List<Film> getFilmsByCategorie(Long categorieId) {
        return filmRepository.findByCategorieId(categorieId);
    }
}

