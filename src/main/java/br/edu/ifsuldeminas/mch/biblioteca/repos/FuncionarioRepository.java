package br.edu.ifsuldeminas.mch.biblioteca.repos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.edu.ifsuldeminas.mch.biblioteca.model.Funcionario;

@Repository
public interface FuncionarioRepository extends JpaRepository<Funcionario, Integer> {
	Optional<Funcionario> findByEmail(String email);

	boolean existsByEmail(String email);
}
