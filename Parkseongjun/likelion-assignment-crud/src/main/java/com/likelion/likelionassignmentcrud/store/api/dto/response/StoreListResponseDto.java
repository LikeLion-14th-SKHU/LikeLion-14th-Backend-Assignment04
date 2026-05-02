package com.likelion.likelionassignmentcrud.store.api.dto.response;

import lombok.Builder;

import java.util.List;

@Builder
public record StoreListResponseDto(
        List<StoreInfoResponseDto> products
) {
    public static StoreListResponseDto from(List<StoreInfoResponseDto> products) {
        return StoreListResponseDto.builder()
                .products(products)
                .build();
    }
}
