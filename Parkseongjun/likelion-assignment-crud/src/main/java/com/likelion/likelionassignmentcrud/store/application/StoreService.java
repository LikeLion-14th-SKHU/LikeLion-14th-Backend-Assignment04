package com.likelion.likelionassignmentcrud.store.application;

import com.likelion.likelionassignmentcrud.common.exception.BusinessException;
import com.likelion.likelionassignmentcrud.common.response.code.ErrorCode;
import com.likelion.likelionassignmentcrud.store.api.dto.request.StoreSaveRequestDto;
import com.likelion.likelionassignmentcrud.store.api.dto.request.StoreUpdateRequestDto;
import com.likelion.likelionassignmentcrud.store.api.dto.response.StoreInfoResponseDto;
import com.likelion.likelionassignmentcrud.store.api.dto.response.StoreListResponseDto;
import com.likelion.likelionassignmentcrud.store.domain.Store;
import com.likelion.likelionassignmentcrud.store.domain.repository.StoreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StoreService {
    private final StoreRepository storeRepository;

    // 상품 정보 저장
    @Transactional
    public void productSave(StoreSaveRequestDto storeSaveRequestDto) {
        Store product = Store.builder()
                .name(storeSaveRequestDto.name())
                .price(storeSaveRequestDto.price())
                .build();

        storeRepository.save(product);
    }

    // 상품id로 상품1개 조회
    public StoreInfoResponseDto productFindOne(Long productId) {
        Store product = storeRepository.findById(productId)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.STORE_NOT_FOUND_EXCEPTION,
                        ErrorCode.STORE_NOT_FOUND_EXCEPTION.getMessage() + productId
                ));
        return StoreInfoResponseDto.from(product);
    }

    // 상품 전체 조회
    public Page<StoreInfoResponseDto> productFindAll(Pageable pageable) {
        Page<Store> products = storeRepository.findAll(pageable);
        return products.map(StoreInfoResponseDto::from);
    }

    // 상품 정보 수정
    @Transactional
    public void productUpdate(Long productId, StoreUpdateRequestDto storeUpdateRequestDto) {
        Store product = storeRepository.findById(productId)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.STORE_NOT_FOUND_EXCEPTION,
                        ErrorCode.STORE_NOT_FOUND_EXCEPTION.getMessage() + productId
                ));
        product.update(storeUpdateRequestDto);
    }

    // 상품 정보 삭제
    @Transactional
    public void productDelete(Long productId) {
        Store product = storeRepository.findById(productId)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.STORE_NOT_FOUND_EXCEPTION,
                        ErrorCode.STORE_NOT_FOUND_EXCEPTION.getMessage() + productId
                ));
        storeRepository.delete(product);
    }
}
