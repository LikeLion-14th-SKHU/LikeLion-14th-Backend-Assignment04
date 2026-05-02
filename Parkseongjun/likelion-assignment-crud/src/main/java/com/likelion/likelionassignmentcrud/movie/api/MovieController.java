package com.likelion.likelionassignmentcrud.movie.api;

import com.likelion.likelionassignmentcrud.common.response.code.SuccessCode;
import com.likelion.likelionassignmentcrud.common.template.ApiResTemplate;
import com.likelion.likelionassignmentcrud.movie.api.dto.request.MovieSaveRequestDto;
import com.likelion.likelionassignmentcrud.movie.api.dto.request.MovieUpdateRequestDto;
import com.likelion.likelionassignmentcrud.movie.api.dto.response.MovieInfoResponseDto;
import com.likelion.likelionassignmentcrud.movie.application.MovieService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/movie")
@Tag(name = "영화 API", description = "영화 관리하는 api")
public class MovieController {

    private final MovieService movieService;

    // 영화 지정
    @PostMapping()
    @Operation(summary = "영화 저장", description = "영화 저장 설명란입니다.")
    public ApiResTemplate<Void> movieSave(@RequestBody @Valid MovieSaveRequestDto movieSaveRequestDto) {
        movieService.movieSave(movieSaveRequestDto);
        return ApiResTemplate.successWithNoContent(SuccessCode.MOVIE_SAVE_SUCCESS);
    }

    // 영화 전체 조회
    @GetMapping("/all")
    @Operation(summary = "영화 전체 조회", description = "영화 전체 조회")
    public ApiResTemplate<Page<MovieInfoResponseDto>> movieFindAll(
            @ParameterObject
            @PageableDefault(
                    size = 10,
                    sort = "movieId",
                    direction = Sort.Direction.ASC
            ) Pageable pageable
            ) {
        Page<MovieInfoResponseDto> movies = movieService.movieFindAll(pageable);
        return ApiResTemplate.successResponse(SuccessCode.GET_SUCCESS, movies);
    }

    // 영화 id를 통해 특정 영화 조회
    @GetMapping("/{movieId}")
    public ApiResTemplate<MovieInfoResponseDto> movieFindOne(@PathVariable("movieId") Long movieId) {
        MovieInfoResponseDto movieInfoResponseDto = movieService.movieFindOne(movieId);
        return ApiResTemplate.successResponse(SuccessCode.GET_SUCCESS, movieInfoResponseDto);
    }

    // 영화 id를 통한 영화 정보 수정
    @PatchMapping("/{movieId}")
    @Operation(summary = "영화 업데이트", description = "영화 업데이트")
    public ApiResTemplate<Void> movieUpdate(@PathVariable("movieId") Long movieId,
                                              @RequestBody @Valid MovieUpdateRequestDto movieUpdateRequestDto) {
        movieService.movieUpdate(movieId, movieUpdateRequestDto);
        return ApiResTemplate.successWithNoContent(SuccessCode.MOVIE_UPDATE_SUCCESS);
    }

    // 영화 id를 통한 영화 정보 삭제
    @DeleteMapping("/{movieId}")
    @Operation(summary = "영화 삭제", description = "영화 삭제")
    public ApiResTemplate<Void> movieDelete(@PathVariable("movieId") Long movieId) {
        movieService.movieDelete(movieId);
        return ApiResTemplate.successWithNoContent(SuccessCode.MOVIE_DELETE_SUCCESS);
    }
}


