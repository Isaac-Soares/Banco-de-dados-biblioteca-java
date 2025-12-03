package br.edu.ceub.biblioteca;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EmprestimoRepository 
         extends JpaRepository<Emprestimo, Long> {

}