package com.likelion.likelionassignmentcrud.movie.domain;

import com.likelion.likelionassignmentcrud.movie.api.dto.request.MovieUpdateRequestDto;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Long movieId;

    private String name;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Genre genre;

    @Builder
    private Movie(String name, Genre genre){
        this.name = name;
        this.genre = genre;
    }

    public void update(MovieUpdateRequestDto movieUpdateRequestDto) {
        this.name = movieUpdateRequestDto.name();
        this.genre = movieUpdateRequestDto.genre();
    }
}

