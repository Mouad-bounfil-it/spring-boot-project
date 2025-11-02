package com.example.filmotheque.controller;

import com.example.filmotheque.entity.Film;
import com.example.filmotheque.service.IServiceCategorie;
import com.example.filmotheque.service.IServiceFilm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/film")
public class FilmController {
    
    @Autowired
    private IServiceFilm serviceFilm;
    
    @Autowired
    private IServiceCategorie serviceCategorie;
    
    @GetMapping("/all")
    public String getAllFilms(Model model) {
        model.addAttribute("films", serviceFilm.getAllFilms());
        return "affiche";
    }
    
    @GetMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String showAddForm(Model model) {
        model.addAttribute("film", new Film());
        model.addAttribute("categories", serviceCategorie.getAllCategories());
        return "form";
    }
    
    @PostMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String addFilm(@ModelAttribute Film film) {
        serviceFilm.saveFilm(film);
        return "redirect:/film/all";
    }
    
    @GetMapping("/update/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String showUpdateForm(@PathVariable Long id, Model model) {
        Film film = serviceFilm.getFilmById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid film Id:" + id));
        model.addAttribute("film", film);
        model.addAttribute("categories", serviceCategorie.getAllCategories());
        return "form";
    }
    
    @PostMapping("/update/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateFilm(@PathVariable Long id, @ModelAttribute Film film) {
        film.setId(id);
        serviceFilm.saveFilm(film);
        return "redirect:/film/all";
    }
    
    @GetMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteFilm(@PathVariable Long id) {
        serviceFilm.deleteFilm(id);
        return "redirect:/film/all";
    }
}

