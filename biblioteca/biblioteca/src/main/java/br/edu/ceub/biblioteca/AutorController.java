package br.edu.ceub.biblioteca;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/autores")
public class AutorController {

    @Autowired
    AutorRepository autorRepository;

    @GetMapping("/{id}")
    public Autor buscarAutorPorId(@PathVariable Long id) {
        Optional<Autor> autor = autorRepository.findById(id);
        return autor.orElse(null);
    }

    @GetMapping
    public List<Autor> listarAutores() {
        return autorRepository.findAll();
    }

    @PostMapping
    public Autor salvarAutor(@RequestBody Autor autor) {
        return autorRepository.save(autor);
    }

    @DeleteMapping("/{id}")
    public void deletarAutor(@PathVariable Long id) {
        autorRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public Autor atualizarAutor(@PathVariable Long id, @RequestBody Autor autor) {
        Optional<Autor> o = autorRepository.findById(id);
        if(o.isPresent()) {
            Autor a = o.get();
            a.setNome(autor.getNome());
            return autorRepository.save(a);
        }
        return null;
    }
}