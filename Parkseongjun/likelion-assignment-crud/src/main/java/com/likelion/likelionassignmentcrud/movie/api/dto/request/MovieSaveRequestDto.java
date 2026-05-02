package com.likelion.likelionassignmentcrud.movie.api.dto.request;

import com.likelion.likelionassignmentcrud.movie.domain.Genre;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record MovieSaveRequestDto(

        @NotBlank(message = "영화 이름은 필수 입력사항입니다.")
        @Size(min = 1, max = 50, message = "영화 이름은 1자 이상 50자 이하로 입력해주세요.")
        String name,

        @NotNull(message = "영화 장르는 필수 입력사항입니다.")
        Genre genre
) {
}
