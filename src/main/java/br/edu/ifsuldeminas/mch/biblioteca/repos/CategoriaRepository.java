package br.edu.ifsuldeminas.mch.biblioteca.repos;

import br.edu.ifsuldeminas.mch.biblioteca.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {

}
