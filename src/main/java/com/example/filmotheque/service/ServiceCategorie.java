package com.example.filmotheque.service;

import com.example.filmotheque.entity.Categorie;
import com.example.filmotheque.repository.CategorieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ServiceCategorie implements IServiceCategorie {
    
    @Autowired
    private CategorieRepository categorieRepository;
    
    @Override
    public List<Categorie> getAllCategories() {
        return categorieRepository.findAll();
    }
    
    @Override
    public Optional<Categorie> getCategorieById(Long id) {
        return categorieRepository.findById(id);
    }
    
    @Override
    public Categorie saveCategorie(Categorie categorie) {
        return categorieRepository.save(categorie);
    }
    
    @Override
    public void deleteCategorie(Long id) {
        categorieRepository.deleteById(id);
    }
}

