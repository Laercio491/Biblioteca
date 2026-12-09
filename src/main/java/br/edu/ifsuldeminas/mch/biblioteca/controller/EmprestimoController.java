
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

import br.edu.ifsuldeminas.mch.biblioteca.model.Emprestimo;
import br.edu.ifsuldeminas.mch.biblioteca.model.Livro;
import br.edu.ifsuldeminas.mch.biblioteca.model.Usuario;

import br.edu.ifsuldeminas.mch.biblioteca.repos.EmprestimoRepository;
import br.edu.ifsuldeminas.mch.biblioteca.repos.LivroRepository;
import br.edu.ifsuldeminas.mch.biblioteca.repos.UsuarioRepository;

@Controller
public class EmprestimoController {

	@Autowired
	private EmprestimoRepository emprestimoRepo;

	@Autowired
	private LivroRepository livroRepo;

	@Autowired
	private UsuarioRepository usuarioRepo;

	private void carregarListas(Model model) {

		List<Livro> livros = livroRepo.findAll();
		List<Usuario> usuarios = usuarioRepo.findAll();

		model.addAttribute("livrosList", livros);
		model.addAttribute("usuariosList", usuarios);
	}

	@GetMapping("/emprestimos")
	public String listEmprestimos(Model model) {

		List<Emprestimo> emprestimos = emprestimoRepo.findAll();

		model.addAttribute("emprestimosList", emprestimos);

		return "emprestimos";
	}

	@GetMapping("/emprestimos/form")
	public String emprestimoForm(@ModelAttribute("emprestimo") Emprestimo emprestimo, Model model) {

		emprestimo.setUsuario(new Usuario());
		emprestimo.setLivro(new Livro());

		carregarListas(model);

		return "emprestimo_form";
	}

	@PostMapping("/emprestimos/save")
	public String emprestimoSave(@Valid @ModelAttribute("emprestimo") Emprestimo emprestimo,
			BindingResult bindingResult, Model model) {

		// Verifica se um usuário foi selecionado
		if (emprestimo.getUsuario() == null || emprestimo.getUsuario().getId() == null) {

			bindingResult.rejectValue("usuario.id", "erro.usuario", "Selecione um usuário.");

		} else {

			Optional<Usuario> usuarioOpt = usuarioRepo.findById(emprestimo.getUsuario().getId());

			if (usuarioOpt.isPresent()) {
				emprestimo.setUsuario(usuarioOpt.get());
			} else {
				bindingResult.rejectValue("usuario.id", "erro.usuario", "Usuário não encontrado.");
			}
		}

		// Verifica se um livro foi selecionado
		if (emprestimo.getLivro() == null || emprestimo.getLivro().getId() == null) {

			bindingResult.rejectValue("livro.id", "erro.livro", "Selecione um livro.");

		} else {

			Optional<Livro> livroOpt = livroRepo.findById(emprestimo.getLivro().getId());

			if (livroOpt.isPresent()) {
				emprestimo.setLivro(livroOpt.get());
			} else {
				bindingResult.rejectValue("livro.id", "erro.livro", "Livro não encontrado.");
			}
		}

		// Verifica se a devolução não é anterior ao empréstimo
		if (emprestimo.getDataEmprestimo() != null && emprestimo.getDataDevolucao() != null
				&& emprestimo.getDataDevolucao().isBefore(emprestimo.getDataEmprestimo())) {

			bindingResult.rejectValue("dataDevolucao", "erro.dataDevolucao",
					"A devolução não pode ser anterior ao empréstimo.");
		}

		// Se houver erros, retorna ao formulário
		if (bindingResult.hasErrors()) {

			carregarListas(model);

			return "emprestimo_form";
		}

		// Salva o empréstimo
		emprestimoRepo.save(emprestimo);

		return "redirect:/emprestimos";
	}

	@GetMapping("/emprestimos/update/{id}")
	public String emprestimoUpdate(@PathVariable("id") Integer id, Model model) {

		Optional<Emprestimo> emprestimoOpt = emprestimoRepo.findById(id);

		if (emprestimoOpt.isPresent()) {
			model.addAttribute("emprestimo", emprestimoOpt.get());
		} else {
			throw new IllegalArgumentException("Id de empréstimo inválido.");
		}

		carregarListas(model);

		return "emprestimo_form";
	}

	@GetMapping("/emprestimos/delete/{id}")
	public String emprestimoDelete(@PathVariable("id") Integer id) {

		Optional<Emprestimo> emprestimoOpt = emprestimoRepo.findById(id);

		if (emprestimoOpt.isPresent()) {
			emprestimoRepo.delete(emprestimoOpt.get());
		} else {
			throw new IllegalArgumentException("Id de empréstimo inválido.");
		}

		return "redirect:/emprestimos";
	}
}
