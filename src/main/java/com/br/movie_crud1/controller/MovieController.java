package com.br.movie_crud1.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.br.movie_crud1.entity.Movie;
import com.br.movie_crud1.repositary.MovieRepository;


@Controller

public class MovieController {

public MovieController(MovieRepository repository) {

		this.repository = repository;
	}

MovieRepository repository;

@GetMapping("/")
public String loadMain(ModelMap map) {
	List<Movie> movies = repository.findAll();
	if (!movies.isEmpty())
		map.put("movies", movies);
	return "main.html";
}

@GetMapping("/add")
public String loadAdd() {
	return "add.html";
}

@PostMapping("/add")
public String add(Movie movie, RedirectAttributes attributes) {
	repository.save(movie);
	attributes.addFlashAttribute("message", "Movie Record Added Success");
	return "redirect:/";
}
}
