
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

import br.edu.ifsuldeminas.mch.biblioteca.model.Categoria;
import br.edu.ifsuldeminas.mch.biblioteca.model.Livro;
import br.edu.ifsuldeminas.mch.biblioteca.repos.CategoriaRepository;
import br.edu.ifsuldeminas.mch.biblioteca.repos.LivroRepository;
import jakarta.validation.Valid;

@Controller
public class LivroController {

	@Autowired
	private LivroRepository livroRepo;

	@Autowired
	private CategoriaRepository categoriaRepo;

	@GetMapping("/livros")
	public String listLivros(Model model) {
		List<Livro> livros = livroRepo.findAllByOrderByCategoriaOrdemAsc();
		model.addAttribute("livrosList", livros);

		return "livros";
	}

	@GetMapping("/livros/form")
	public String livroForm(@ModelAttribute("livro") Livro livro, Model model) {

		livro.setCategoria(new Categoria());

		model.addAttribute("categoriasList", categoriaRepo.findAll());
		return "livro_form";
	}

	@PostMapping("/livros/save")
	public String livroSave(@Valid @ModelAttribute("livro") Livro livro, BindingResult result, Model model) {

		if (livro.getCategoria() == null || livro.getCategoria().getId() == null) {

			result.rejectValue("categoria", "error.categoria", "Selecione uma categoria.");

			model.addAttribute("categoriasList", categoriaRepo.findAll());

			return "livro_form";
		}

		Optional<Categoria> categoria = categoriaRepo.findById(livro.getCategoria().getId());

		if (categoria.isEmpty()) {

			result.rejectValue("categoria", "error.categoria", "Categoria não encontrada.");

			model.addAttribute("categoriasList", categoriaRepo.findAll());

			return "livro_form";
		}

		if (result.hasErrors()) {
			model.addAttribute("categoriasList", categoriaRepo.findAll());
			return "livro_form";
		}

		livro.setCategoria(categoria.get());

		livroRepo.save(livro);

		return "redirect:/livros";
	}

	@GetMapping("/livros/update/{id}")
	public String livroUpdate(@PathVariable("id") Integer id, Model model, Livro livro) {

		livro.setCategoria(new Categoria());

		model.addAttribute("categoriasList", categoriaRepo.findAll());

		Optional<Livro> livroOpt = livroRepo.findById(id);

		if (livroOpt.isPresent()) {
			model.addAttribute("livro", livroOpt.get());
		} else {
			throw new IllegalArgumentException("Id de livro inválido.");
		}

		return "livro_form";
	}

	@GetMapping("/livros/delete/{id}")
	public String livroDelete(@PathVariable("id") Integer id) {

		Optional<Livro> livroOpt = livroRepo.findById(id);

		if (livroOpt.isPresent()) {
			livroRepo.delete(livroOpt.get());
		} else {
			throw new IllegalArgumentException("Id de livro inválido.");
		}

		return "redirect:/livros";
	}
}
