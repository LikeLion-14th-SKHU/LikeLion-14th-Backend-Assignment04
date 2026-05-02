package com.likelion.likelionassignmentcrud.movie.api.dto.response;

import com.likelion.likelionassignmentcrud.movie.domain.Genre;
import com.likelion.likelionassignmentcrud.movie.domain.Movie;
import lombok.Builder;

@Builder
public record MovieInfoResponseDto(
        Long movieId,
        String name,
        Genre genre
) {
    public static MovieInfoResponseDto from(Movie movie) {
        return MovieInfoResponseDto.builder()
                .movieId(movie.getMovieId())
                .name(movie.getName())
                .genre(movie.getGenre())
                .build();
    }
}
