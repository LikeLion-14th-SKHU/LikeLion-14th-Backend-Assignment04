package com.likelion.likelionassignmentcrud.store.api;

import com.likelion.likelionassignmentcrud.common.response.code.SuccessCode;
import com.likelion.likelionassignmentcrud.common.template.ApiResTemplate;
import com.likelion.likelionassignmentcrud.store.api.dto.request.StoreSaveRequestDto;
import com.likelion.likelionassignmentcrud.store.api.dto.request.StoreUpdateRequestDto;
import com.likelion.likelionassignmentcrud.store.api.dto.response.StoreInfoResponseDto;
import com.likelion.likelionassignmentcrud.store.api.dto.response.StoreListResponseDto;
import com.likelion.likelionassignmentcrud.store.application.StoreService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/store")
@Tag(name = "STORE API", description = "매점 관리하는 api")
public class StoreController {

    private final StoreService storeService;

    // 상품 저장
    @PostMapping()
    @Operation(summary = "상품 저장", description = "상품 저장")
    public ApiResTemplate<Void> productSave(@RequestBody @Valid StoreSaveRequestDto storeSaveRequestDto) {
        storeService.productSave(storeSaveRequestDto);
        return ApiResTemplate.successWithNoContent(SuccessCode.MOVIE_SAVE_SUCCESS);
    }

    // 상품 전체 조회
    @GetMapping("/all")
    @Operation(summary = "상품 전체 조회", description = "상품 전체 조회")
    public ApiResTemplate<Page<StoreInfoResponseDto>> productFindAll(
            @ParameterObject
            @PageableDefault(
                    size = 10,
                    sort = "productId",
                    direction = Sort.Direction.ASC
            ) Pageable pageable
            ) {
        Page<StoreInfoResponseDto> products = storeService.productFindAll(pageable);
        return ApiResTemplate.successResponse(SuccessCode.GET_SUCCESS, products);
    }

    // 상품 id를 기준으로 상품 정보 조회
    @GetMapping("/{productId}")
    @Operation(summary = "상품 id로 조회", description = "상품 id로 조회")
    public ApiResTemplate<StoreInfoResponseDto> productFindOne(@PathVariable("productId") Long productId) {
        StoreInfoResponseDto storeInfoResponseDto = storeService.productFindOne(productId);
        return ApiResTemplate.successResponse(SuccessCode.GET_SUCCESS, storeInfoResponseDto);
    }

    // 상품 id를 기준으로 상품 정보 수정
    @PatchMapping("/{productId}")
    @Operation(summary = "상품 id로 수정", description = "상품 id로 수정")
    public ApiResTemplate<Void> productUpdate(
            @PathVariable("productId") Long productId,
            @RequestBody @Valid StoreUpdateRequestDto storeUpdateRequestDto) {
        storeService.productUpdate(productId, storeUpdateRequestDto);
        return ApiResTemplate.successWithNoContent(SuccessCode.STORE_DELETE_SUCCESS);
    }

    // 상품 id를 기준으로 상품 정보 삭제
    @DeleteMapping("/{productId}")
    @Operation(summary = "상품 id로 삭제", description = "상품 id로 삭제")
    public ApiResTemplate<Void> productDelete(
            @PathVariable("productId") Long productId) {
        storeService.productDelete(productId);
        return ApiResTemplate.successWithNoContent(SuccessCode.STORE_DELETE_SUCCESS);
    }
}
