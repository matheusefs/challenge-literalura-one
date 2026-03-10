package com.literalura.literalura.repository;

import com.literalura.literalura.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LivroRepository extends JpaRepository<Livro, Long> {

    // Verifica se livro já existe pelo título
    boolean existsByTitulo(String titulo);

    // Busca livros por idioma
    List<Livro> findByIdioma(String idioma);

    // Conta livros por idioma
    long countByIdioma(String idioma);
}
