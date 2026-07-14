package com.staynest.controller;

import com.staynest.dto.request.MenuItemRequestDto;
import com.staynest.dto.response.MenuItemResponseDto;
import com.staynest.enums.MenuCategory;
import com.staynest.service.MenuItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/menu-items")
public class MenuItemController {

    private final MenuItemService menuItemService;

    @PostMapping
    public ResponseEntity<MenuItemResponseDto> add(@RequestBody MenuItemRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(menuItemService.addMenuItem(dto));
    }

    @GetMapping
    public ResponseEntity<List<MenuItemResponseDto>> get(
            @RequestParam(required = false) MenuCategory category,
            @RequestParam(required = false) Boolean available) {
        if (category != null) return ResponseEntity.ok(menuItemService.getByCategory(category));
        return ResponseEntity.ok(menuItemService.getAllMenuItems());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuItemResponseDto> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(menuItemService.getMenuItemById(id));
    }

    @PatchMapping("/{id}/availability")
    public ResponseEntity<MenuItemResponseDto> updateAvailability(@PathVariable Integer id,
                                                                   @RequestParam Boolean value) {
        return ResponseEntity.ok(menuItemService.updateAvailability(id, value));
    }

    @PatchMapping("/{id}/price")
    public ResponseEntity<MenuItemResponseDto> updatePrice(@PathVariable Integer id,
                                                            @RequestParam Double value) {
        return ResponseEntity.ok(menuItemService.updatePrice(id, value));
    }

    public MenuItemController(MenuItemService menuItemService) {
        this.menuItemService = menuItemService;
    }
}
