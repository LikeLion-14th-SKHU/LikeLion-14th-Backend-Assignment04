package com.likelion.likelionassignmentcrud.store.api.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record StoreUpdateRequestDto(

        @NotBlank(message = "굿즈 이름은 필수 입력사항입니다.")
        @Size(min = 1, max = 50, message = "굿즈 이름은 1자 이상 50자 이하로 입력해주세요.")
        String name,


        // int price를 어노테이션 없이 사용하면 이름만 수정하고 싶을때 가격 미입력시 상품가격이 기존 가격에서 0으로 강제 수정됨
        // 이 현상을 방지하기 위해 가격도 필수 입력사항으로 넣음
        @NotNull(message = "가격을 필수로 입력해야 합니다.")
        @Min(value = 1, message = "가격은 1원 이상이어야 합니다.")
        Integer price
) {
}
