package com.example.filmotheque.controller;

import com.example.filmotheque.entity.Categorie;
import com.example.filmotheque.service.IServiceCategorie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categorie")
public class CategorieController {
    
    @Autowired
    private IServiceCategorie serviceCategorie;
    
    @GetMapping("/all")
    public String getAllCategories(Model model) {
        model.addAttribute("categories", serviceCategorie.getAllCategories());
        return "categories";
    }
    
    @GetMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String showAddForm(Model model) {
        model.addAttribute("categorie", new Categorie());
        return "categorie-form";
    }
    
    @PostMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String addCategorie(@ModelAttribute Categorie categorie) {
        serviceCategorie.saveCategorie(categorie);
        return "redirect:/categorie/all";
    }
    
    @GetMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteCategorie(@PathVariable Long id) {
        serviceCategorie.deleteCategorie(id);
        return "redirect:/categorie/all";
    }
}

