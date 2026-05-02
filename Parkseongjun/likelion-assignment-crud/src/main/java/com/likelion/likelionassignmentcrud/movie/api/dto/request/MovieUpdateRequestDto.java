package com.likelion.likelionassignmentcrud.movie.api.dto.request;

import com.likelion.likelionassignmentcrud.movie.domain.Genre;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record MovieUpdateRequestDto(

        @NotBlank(message = "영화 이름은 필수 입력사항입니다.")
        String name,

        @NotNull(message = "영화 장르는 필수 입력사항입니다.")
        Genre genre
) {
}
