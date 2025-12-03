package br.edu.ceub.biblioteca;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository 
         extends JpaRepository<Usuario, Long> {

}