package com.likelion.likelionassignmentcrud.menu.application;

import com.likelion.likelionassignmentcrud.menu.api.dto.request.MenuSaveRequestDto;
import com.likelion.likelionassignmentcrud.menu.api.dto.request.MenuUpdateRequestDto;
import com.likelion.likelionassignmentcrud.menu.api.dto.response.MenuInfoResponseDto;
import com.likelion.likelionassignmentcrud.menu.api.dto.response.MenuListResponseDto;
import com.likelion.likelionassignmentcrud.menu.domain.Menu;
import com.likelion.likelionassignmentcrud.menu.domain.repository.MenuRepository;
import com.likelion.likelionassignmentcrud.restaurant.domain.Restaurant;
import com.likelion.likelionassignmentcrud.restaurant.domain.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MenuService {
    private final MenuRepository menuRepository;
    private final RestaurantRepository restaurantRepository;

    // 메뉴 저장
    @Transactional
    public void menuSave(MenuSaveRequestDto menuSaveRequestDto) {
        Restaurant restaurant = restaurantRepository.findById(menuSaveRequestDto.restaurantId())
                .orElseThrow(IllegalArgumentException::new);

        Menu menu = Menu.builder()
                .name(menuSaveRequestDto.name())
                .price(menuSaveRequestDto.price())
                .restaurant(restaurant)
                .build();
        menuRepository.save(menu);
    }

    // 단일 메뉴 조회
    public MenuInfoResponseDto menuFindOne(Long menuId) {
        Menu menu = menuRepository.findById(menuId).orElseThrow(IllegalArgumentException::new);
        return MenuInfoResponseDto.from(menu);
    }

    // 메뉴 모두 조회
    public MenuListResponseDto menuFindAll() {
        List<Menu> menus = menuRepository.findAll();
        List<MenuInfoResponseDto> menuInfoResponseDtoList = menus.stream()
                .map(MenuInfoResponseDto::from)
                .toList();
        return MenuListResponseDto.from(menuInfoResponseDtoList);
    }

    // 특정 음식점의 메뉴들만 조회
    public MenuListResponseDto menuFindAllByRestaurant(Long restaurantId) {
        // Repository에 추가한 findByRestaurantId 메서드 사용
        List<Menu> menus = menuRepository.findByRestaurant_RestaurantId(restaurantId);

        List<MenuInfoResponseDto> menuInfoResponseDtoList = menus.stream()
                .map(MenuInfoResponseDto::from)
                .toList();

        return MenuListResponseDto.from(menuInfoResponseDtoList);
    }

    // 메뉴 정보 수정
    @Transactional
    public void menuUpdate(Long menuId, MenuUpdateRequestDto menuUpdateRequestDto) {
        Menu menu = menuRepository.findById(menuId).orElseThrow(IllegalArgumentException::new);
        menu.update(menuUpdateRequestDto);
    }

    // 메뉴 정보 삭제
    @Transactional
    public void menuDelete(Long menuId) {
        Menu menu = menuRepository.findById(menuId).orElseThrow(IllegalArgumentException::new);
        menuRepository.delete(menu);
    }
}