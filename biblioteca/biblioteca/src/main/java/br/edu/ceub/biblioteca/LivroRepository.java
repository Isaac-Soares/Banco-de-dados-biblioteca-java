package br.edu.ceub.biblioteca;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository 
         extends JpaRepository<Livro, Long> {

}