package com.likelion.likelionassignmentcrud.movie.domain.repository;

import com.likelion.likelionassignmentcrud.movie.domain.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
