package br.edu.ceub.biblioteca;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepository 
         extends JpaRepository<Autor, Long> {

}