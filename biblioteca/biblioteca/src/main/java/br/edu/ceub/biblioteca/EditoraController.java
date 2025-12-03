package br.edu.ceub.biblioteca;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/editoras")
public class EditoraController {

    @Autowired
    EditoraRepository editoraRepository;

    @GetMapping("/{id}")
    public Editora buscarEditoraPorId(@PathVariable Long id) {
        Optional<Editora> editora = editoraRepository.findById(id);
        return editora.orElse(null);
    }
    
    @GetMapping
    public List<Editora> listarEditoras() {
        return editoraRepository.findAll();
    }

    @PostMapping
    public Editora salvarEditora(@RequestBody Editora editora) {
        return editoraRepository.save(editora);
    }

    @DeleteMapping("/{id}")
    public void deletarEditora(@PathVariable Long id) {
        editoraRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public Editora atualizarEditora(@PathVariable Long id, @RequestBody Editora editora) {
        Optional<Editora> o = editoraRepository.findById(id);
        if(o.isPresent()) {
            Editora e = o.get();
            e.setNome(editora.getNome());
            e.setCnpj(editora.getCnpj());
            return editoraRepository.save(e);
        }
        return null;
    }
}