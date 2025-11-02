package com.example.filmotheque.service;

import com.example.filmotheque.entity.Categorie;

import java.util.List;
import java.util.Optional;

public interface IServiceCategorie {
    List<Categorie> getAllCategories();
    Optional<Categorie> getCategorieById(Long id);
    Categorie saveCategorie(Categorie categorie);
    void deleteCategorie(Long id);
}

