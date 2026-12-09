
package br.edu.ifsuldeminas.mch.biblioteca.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;

import br.edu.ifsuldeminas.mch.biblioteca.model.Categoria;
import br.edu.ifsuldeminas.mch.biblioteca.repos.CategoriaRepository;

@Controller
public class CategoriaController {

    @Autowired
    private CategoriaRepository categoriaRepo;

    @GetMapping("/categorias")
    public String categorias(Model model) {
        model.addAttribute("categoriasList", categoriaRepo.findAll());
        return "categorias";
    }

    @GetMapping("/categorias/form")
    public String categoriaForm(@ModelAttribute("categoria") Categoria categoria) {
        return "categoria_form";
    }

    @PostMapping("/categorias/save")
    public String categoriaSave(
            @Valid @ModelAttribute("categoria") Categoria categoria,
            BindingResult result) {

        if (result.hasErrors()) {
            return "categoria_form";
        }

        categoriaRepo.save(categoria);
        return "redirect:/categorias";
    }

    @GetMapping("/categorias/update/{id}")
    public String categoriaUpdate(@PathVariable Integer id, Model model) {
        Optional<Categoria> categoria = categoriaRepo.findById(id);

        if (categoria.isPresent()) {
            model.addAttribute("categoria", categoria.get());
            return "categoria_form";
        }

        return "redirect:/categorias";
    }

    @GetMapping("/categorias/delete/{id}")
    public String categoriaDelete(@PathVariable Integer id) {
        Optional<Categoria> categoria = categoriaRepo.findById(id);

        if (categoria.isPresent()) {
            categoriaRepo.delete(categoria.get());
        }

        return "redirect:/categorias";
    }
}
