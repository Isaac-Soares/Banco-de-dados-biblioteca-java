package br.edu.ceub.biblioteca;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/emprestimos")
public class EmprestimoController {

    @Autowired
    EmprestimoRepository emprestimoRepository;

    @GetMapping("/{id}")
    public Emprestimo buscarEmprestimoPorId(@PathVariable Long id) {
        Optional<Emprestimo> emprestimo = emprestimoRepository.findById(id);
        return emprestimo.orElse(null);
    }
    
    @GetMapping
    public List<Emprestimo> listarEmprestimos() {
        return emprestimoRepository.findAll();
    }

    @PostMapping
    public Emprestimo salvarEmprestimo(@RequestBody Emprestimo emprestimo) {
        return emprestimoRepository.save(emprestimo);
    }

    @DeleteMapping("/{id}")
    public void deletarEmprestimo(@PathVariable Long id) {
        emprestimoRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public Emprestimo atualizarEmprestimo(@PathVariable Long id, @RequestBody Emprestimo emprestimo) {
        Optional<Emprestimo> o = emprestimoRepository.findById(id);
        if(o.isPresent()) {
            Emprestimo e = o.get();
            e.setDataEmprestimo(emprestimo.getDataEmprestimo());
            e.setDataDevolucaoPrevista(emprestimo.getDataDevolucaoPrevista());
            e.setUsuario(emprestimo.getUsuario());
            // Se desejar atualizar a lista de livros também, adicione:
            // e.setLivros(emprestimo.getLivros()); // (Requer getter/setter na entidade Emprestimo para a lista)
            return emprestimoRepository.save(e);
        }
        return null;
    }
}