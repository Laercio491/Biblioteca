package br.edu.ifsuldeminas.mch.biblioteca.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.edu.ifsuldeminas.mch.biblioteca.model.Livro;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Integer> {
// Ela é o DAO
	List<Livro> findAllByOrderByCategoriaOrdemAsc();
}
