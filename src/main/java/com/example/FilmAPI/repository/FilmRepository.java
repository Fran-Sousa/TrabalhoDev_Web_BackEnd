package com.example.FilmAPI.repository;


import com.example.FilmAPI.model.Film;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FilmRepository extends JpaRepository<Film, String> {
    List <Film> findByNome(String nome);
}
