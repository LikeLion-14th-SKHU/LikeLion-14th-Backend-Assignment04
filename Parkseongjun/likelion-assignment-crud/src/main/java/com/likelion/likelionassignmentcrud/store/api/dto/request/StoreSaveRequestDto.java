package com.likelion.likelionassignmentcrud.store.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record StoreSaveRequestDto(

        @NotBlank(message = "굿즈 이름은 필수 입력사항입니다.")
        @Size(min = 1, max = 50, message = "굿즈 이름은 1자 이상 50자 이하로 입력해주세요.")
        String name,

        @NotNull(message = "가격을 필수로 입력해야 합니다.")
        Integer price
) {
}
