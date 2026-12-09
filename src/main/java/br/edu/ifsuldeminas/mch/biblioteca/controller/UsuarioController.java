package br.edu.ifsuldeminas.mch.biblioteca.controller;

import java.util.List;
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

import br.edu.ifsuldeminas.mch.biblioteca.model.Usuario;
import br.edu.ifsuldeminas.mch.biblioteca.repos.UsuarioRepository;

@Controller
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepo;

    @GetMapping("/usuarios")
    public String listUsuarios(Model model) {

        List<Usuario> usuarios = usuarioRepo.findAll();
        model.addAttribute("usuariosList", usuarios);

        return "usuarios";
    }

    @GetMapping("/usuarios/form")
    public String usuarioForm(@ModelAttribute("usuario") Usuario usuario) {
        return "usuario_form";
    }

    @PostMapping("/usuarios/save")
    public String usuarioSave(
            @Valid @ModelAttribute("usuario") Usuario usuario,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "usuario_form";
        }

        usuarioRepo.save(usuario);

        return "redirect:/usuarios";
    }

    @GetMapping("/usuarios/update/{id}")
    public String usuarioUpdate(
            @PathVariable("id") Integer id,
            Model model) {

        Optional<Usuario> usuarioOpt = usuarioRepo.findById(id);

        if (usuarioOpt.isPresent()) {
            model.addAttribute("usuario", usuarioOpt.get());
        } else {
            throw new IllegalArgumentException("Id de usuário inválido.");
        }

        return "usuario_form";
    }

    @GetMapping("/usuarios/delete/{id}")
    public String usuarioDelete(@PathVariable("id") Integer id) {

        Optional<Usuario> usuarioOpt = usuarioRepo.findById(id);

        if (usuarioOpt.isPresent()) {
            usuarioRepo.delete(usuarioOpt.get());
        } else {
            throw new IllegalArgumentException("Id de usuário inválido.");
        }

        return "redirect:/usuarios";
    }
}
