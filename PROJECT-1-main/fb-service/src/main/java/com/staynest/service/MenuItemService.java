package com.staynest.service;

import com.staynest.dto.request.MenuItemRequestDto;
import com.staynest.dto.response.MenuItemResponseDto;
import com.staynest.enums.MenuCategory;
import java.util.List;

public interface MenuItemService {
    MenuItemResponseDto addMenuItem(MenuItemRequestDto dto);
    List<MenuItemResponseDto> getAllMenuItems();
    MenuItemResponseDto getMenuItemById(Integer id);
    List<MenuItemResponseDto> getByCategory(MenuCategory category);
    MenuItemResponseDto updateAvailability(Integer id, Boolean available);
    MenuItemResponseDto updatePrice(Integer id, Double price);
}
