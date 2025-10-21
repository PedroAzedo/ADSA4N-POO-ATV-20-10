package com.bookmark.Biblioteca.controler;

import com.bookmark.Biblioteca.model.Livro;
import com.bookmark.Biblioteca.server.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/livros")
public class LivroControler {

    @Autowired
    private LivroService livroService;


    @GetMapping
    public List<Livro> listar() {
        return livroService.listar(); // assume existir listar()
    }

    @PutMapping("/{id}/alugar")
    public ResponseEntity<?> alugar(@PathVariable Long id) {
        Optional<Livro> opt = livroService.listarLivro(id);
        if (opt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Livro não encontrado");
        }

        Livro livro = opt.get();

        if (livro.isStatus() == true) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Já Alugado!!");
        }

        livro.setStatus(true);
        livroService.criarLivro(livro);
        return ResponseEntity.ok("Livro alugado com sucesso");
    }

    @GetMapping("/buscar")
    public ResponseEntity<?> listarLivro(@RequestParam Long id) {
        Optional<Livro> opt = livroService.listarLivro(id);
        if (opt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Livro não encontrado");
        }
        return ResponseEntity.ok(opt.get());
    }


}