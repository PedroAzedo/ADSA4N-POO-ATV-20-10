package com.bookmark.Biblioteca.server;

import com.bookmark.Biblioteca.model.Livro;
import com.bookmark.Biblioteca.repository.LivroRepositori;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    @Autowired
    private LivroRepositori livroRepositorio;

    public List<Livro> listar(){
        return livroRepositorio.findAll();
    }

    public Optional<Livro> listarLivro(Long id){
        return livroRepositorio.findById(id);
    }

    public Livro criarLivro(Livro livro){
        return livroRepositorio.save(livro);
    }

    public void delete (Long id){
        livroRepositorio.deleteById(id);
    }




}
