package com.likelion.likelionassignmentcrud.movie.application;

import com.likelion.likelionassignmentcrud.common.exception.BusinessException;
import com.likelion.likelionassignmentcrud.common.response.code.ErrorCode;
import com.likelion.likelionassignmentcrud.movie.api.dto.request.MovieSaveRequestDto;
import com.likelion.likelionassignmentcrud.movie.api.dto.request.MovieUpdateRequestDto;
import com.likelion.likelionassignmentcrud.movie.api.dto.response.MovieInfoResponseDto;
import com.likelion.likelionassignmentcrud.movie.api.dto.response.MovieListResponseDto;
import com.likelion.likelionassignmentcrud.movie.domain.Movie;
import com.likelion.likelionassignmentcrud.movie.domain.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MovieService {
    private final MovieRepository movieRepository;

    // 영화 정보 저장
    @Transactional
    public void movieSave(MovieSaveRequestDto movieSaveRequestDto) {
        Movie movie = Movie.builder()
                .name(movieSaveRequestDto.name())
                .genre(movieSaveRequestDto.genre())
                .build();
        movieRepository.save(movie);
    }

    // 단일 영화 조회
    public MovieInfoResponseDto movieFindOne(Long movieId) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.MOVIE_NOT_FOUND_EXCEPTION,
                        ErrorCode.MOVIE_NOT_FOUND_EXCEPTION.getMessage() + movieId
                ));
        return MovieInfoResponseDto.from(movie);
    }

    // 영화 모두 조회
    public Page<MovieInfoResponseDto> movieFindAll(Pageable pageable) {
        Page<Movie> movies = movieRepository.findAll(pageable);
        return movies.map(MovieInfoResponseDto::from);
    }

    // 영화 정보 수정
    @Transactional
    public void movieUpdate(Long movieId, MovieUpdateRequestDto movieUpdateRequestDto) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.MOVIE_NOT_FOUND_EXCEPTION,
                        ErrorCode.MOVIE_NOT_FOUND_EXCEPTION.getMessage() + movieId
                ));
        movie.update(movieUpdateRequestDto);
    }

    // 영화 정보 삭제
    @Transactional
    public void movieDelete(Long movieId) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.MOVIE_NOT_FOUND_EXCEPTION,
                        ErrorCode.MOVIE_NOT_FOUND_EXCEPTION.getMessage() + movieId
                ));
        movieRepository.delete(movie);
    }
}


