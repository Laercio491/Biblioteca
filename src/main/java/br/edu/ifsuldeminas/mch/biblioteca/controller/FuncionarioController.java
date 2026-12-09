package br.edu.ifsuldeminas.mch.biblioteca.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;

import br.edu.ifsuldeminas.mch.biblioteca.model.Funcionario;
import br.edu.ifsuldeminas.mch.biblioteca.repos.FuncionarioRepository;

@Controller
public class FuncionarioController {

    private final FuncionarioRepository funcionarioRepo;
    private final PasswordEncoder passwordEncoder;

    public FuncionarioController(FuncionarioRepository funcionarioRepo, PasswordEncoder passwordEncoder) {
        this.funcionarioRepo = funcionarioRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/funcionarios")
    public String listarFuncionarios(Model model) {
        List<Funcionario> funcionarios = funcionarioRepo.findAll();
        model.addAttribute("funcionariosList", funcionarios);
        return "funcionarios";
    }

    @GetMapping("/funcionarios/form")
    public String funcionarioForm(Model model) {
        model.addAttribute("funcionario", new Funcionario());
        model.addAttribute("edicao", false);
        return "funcionario_form";
    }

    @PostMapping("/funcionarios/save")
    public String funcionarioSave(@Valid @ModelAttribute("funcionario") Funcionario funcionario,
                                  BindingResult bindingResult, Model model,
                                  RedirectAttributes redirectAttributes) {
        Optional<Funcionario> funcionarioComEmail = funcionarioRepo.findByEmail(funcionario.getEmail());
        if (funcionarioComEmail.isPresent()
                && !funcionarioComEmail.get().getId().equals(funcionario.getId())) {
            bindingResult.rejectValue("email", "funcionario.email", "Este e-mail já¡ está¡ cadastrado.");
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("edicao", funcionario.getId() != null);
            return "funcionario_form";
        }

        boolean novo = funcionario.getId() == null;
        funcionario.setSenha(passwordEncoder.encode(funcionario.getSenha()));
        funcionarioRepo.save(funcionario);
        return "redirect:/funcionarios";
    }

    @GetMapping("/funcionarios/update/{id}")
    public String funcionarioUpdate(@PathVariable("id") Integer id, Model model,
                                    RedirectAttributes redirectAttributes) {
        Optional<Funcionario> funcionarioOpt = funcionarioRepo.findById(id);
        if (funcionarioOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("erro", "FuncionÃ¡rio nÃ£o encontrado.");
            return "redirect:/funcionarios";
        }
        Funcionario funcionario = funcionarioOpt.get();
        funcionario.setSenha("");
        model.addAttribute("funcionario", funcionario);
        model.addAttribute("edicao", true);
        return "funcionario_form";
    }

    @GetMapping("/funcionarios/delete/{id}")
    public String funcionarioDelete(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
        Optional<Funcionario> funcionarioOpt = funcionarioRepo.findById(id);
        if (funcionarioOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("erro", "Funcionário não encontrado.");
            return "redirect:/funcionarios";
        }
        funcionarioRepo.delete(funcionarioOpt.get());
        redirectAttributes.addFlashAttribute("mensagem", "Funcionário excluído com sucesso.");
        return "redirect:/funcionarios";
    }
}
