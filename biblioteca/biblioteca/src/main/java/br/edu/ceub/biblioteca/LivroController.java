package br.edu.ceub.biblioteca;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/livros")
public class LivroController {
	@Autowired
	LivroRepository livroRepository;

	@GetMapping("/{id}")
	public Livro buscarLivroPorId(@PathVariable Long id) {
	    Optional<Livro> livro = livroRepository.findById(id);
	    return livro.orElse(null);
	}
	
	@GetMapping
	public List<Livro> listarPessoas() {
		return livroRepository.findAll();
	}
	
	@PostMapping
	public Livro salvarPessoa(@RequestBody Livro pessoa) {
		return livroRepository.save(pessoa);
	}
	
	@DeleteMapping("/{id}")
	public void deletarPessoa(@PathVariable Long id) {
		livroRepository.deleteById(id);
	}
	
	@PutMapping("/{id}")
	public Livro atualizarPessoa(@PathVariable Long id, @RequestBody Livro livro) {
		Optional<Livro> o = livroRepository.findById(id);
		if(o.isPresent()) {
			Livro l = o.get();
			l.setTitulo(livro.getTitulo());
			l.setAutor(livro.getAutor());
			return livroRepository.save(l);
		}
		return null;
	}
}
