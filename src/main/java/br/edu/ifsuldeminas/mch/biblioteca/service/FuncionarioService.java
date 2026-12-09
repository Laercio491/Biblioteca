package br.edu.ifsuldeminas.mch.biblioteca.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import br.edu.ifsuldeminas.mch.biblioteca.model.Funcionario;
import br.edu.ifsuldeminas.mch.biblioteca.repos.FuncionarioRepository;

@Service
public class FuncionarioService implements UserDetailsService {

    private final FuncionarioRepository funcionarioRepository;

    public FuncionarioService(FuncionarioRepository funcionarioRepository) {
        this.funcionarioRepository = funcionarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Funcionario funcionario = funcionarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Funcionario nao encontrado"));

        return User.withUsername(funcionario.getEmail())
                .password(funcionario.getSenha())
                .roles("FUNCIONARIO")
                .build();
    }
}
