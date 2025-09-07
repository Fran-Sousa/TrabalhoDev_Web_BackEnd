package com.example.FilmAPI.controller;


import com.example.FilmAPI.model.Film;
import com.example.FilmAPI.repository.FilmRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Validator;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/films")
public class FilmController {

    private final Validator validator;
    private FilmRepository filmRepository;

    public FilmController(FilmRepository filmRepository, Validator validator) {
        this.filmRepository = filmRepository;
        this.validator = validator;
    }

    @GetMapping("/{id}")
    public Film obterPorId(@PathVariable("id") String id){
       return filmRepository.findById(id).orElse(null);
    }

    @GetMapping
    public List<Film> buscarTodos(@RequestParam("nome")String nome){
        return filmRepository.findByNome(nome);

    }

    @PostMapping
    public ResponseEntity<Film> salvar(@Valid @RequestBody Film film) {
        film.setId(UUID.randomUUID().toString());
        Film savedFilm = filmRepository.save(film);
        System.out.println("Filme salvo: " + savedFilm);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedFilm);


    }
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable("id")String id){
        filmRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public void atualizar(@PathVariable("id")String id,@RequestBody Film films) {
        films.setId(id);
        filmRepository.save(films);
    }
}
