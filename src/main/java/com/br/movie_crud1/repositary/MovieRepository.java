package com.br.movie_crud1.repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.br.movie_crud1.entity.Movie;



public interface MovieRepository extends JpaRepository<Movie, Long> {

}