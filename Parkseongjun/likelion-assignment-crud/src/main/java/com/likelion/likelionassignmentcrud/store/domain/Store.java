package com.likelion.likelionassignmentcrud.store.domain;

import com.likelion.likelionassignmentcrud.store.api.dto.request.StoreUpdateRequestDto;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Store {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Long productId;

    private String name;

    private int price;


    @Builder
    private Store(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public void update(StoreUpdateRequestDto storeUpdateRequestDto) {
        this.name = storeUpdateRequestDto.name();
        this.price = storeUpdateRequestDto.price();
    }
}
