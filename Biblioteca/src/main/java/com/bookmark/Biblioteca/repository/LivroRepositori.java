package com.bookmark.Biblioteca.repository;


import com.bookmark.Biblioteca.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepositori extends JpaRepository<Livro, Long> {
}
