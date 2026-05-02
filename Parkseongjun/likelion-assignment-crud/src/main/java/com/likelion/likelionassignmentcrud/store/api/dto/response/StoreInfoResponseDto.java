package com.likelion.likelionassignmentcrud.store.api.dto.response;

import com.likelion.likelionassignmentcrud.store.domain.Store;
import lombok.Builder;

@Builder
public record StoreInfoResponseDto(
        Long productId,
        String name,
        int price
) {
    public static StoreInfoResponseDto from(Store store) {
        return StoreInfoResponseDto.builder()
                .productId(store.getProductId())
                .name(store.getName())
                .price(store.getPrice())
                .build();
    }
}
