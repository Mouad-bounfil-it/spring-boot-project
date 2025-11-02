package com.example.filmotheque.repository;

import com.example.filmotheque.entity.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FilmRepository extends JpaRepository<Film, Long> {
    List<Film> findByCategorieId(Long categorieId);
}

