package com.staynest.serviceimpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.staynest.config.ResourceNotFoundException;
import com.staynest.dto.request.MenuItemRequestDto;
import com.staynest.dto.response.MenuItemResponseDto;
import com.staynest.entity.MenuItem;
import com.staynest.enums.MenuCategory;
import com.staynest.repository.MenuItemRepository;
import com.staynest.service.MenuItemService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MenuItemServiceImpl implements MenuItemService {
    private static final Logger log = LoggerFactory.getLogger(MenuItemServiceImpl.class);

    private final MenuItemRepository menuItemRepository;

    private MenuItemResponseDto toDto(MenuItem m) {
        return MenuItemResponseDto.builder()
                .menuItemId(m.getMenuItemId()).name(m.getName()).category(m.getCategory())
                .price(m.getPrice()).isAvailable(m.getIsAvailable()).dietaryTags(m.getDietaryTags()).build();
    }

    public MenuItemServiceImpl(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }
    @Override
    public MenuItemResponseDto addMenuItem(MenuItemRequestDto dto) {
        log.info("Adding menu item: {}", dto.getName());
        MenuItem m = MenuItem.builder().name(dto.getName()).category(dto.getCategory())
                .price(dto.getPrice()).isAvailable(dto.getIsAvailable() != null ? dto.getIsAvailable() : true)
                .dietaryTags(dto.getDietaryTags()).build();
        return toDto(menuItemRepository.save(m));
    }

    @Override
    public List<MenuItemResponseDto> getAllMenuItems() {
        return menuItemRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public MenuItemResponseDto getMenuItemById(Integer id) {
        return toDto(menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("MenuItem not found: " + id)));
    }

    @Override
    public List<MenuItemResponseDto> getByCategory(MenuCategory category) {
        return menuItemRepository.findByCategory(category).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public MenuItemResponseDto updateAvailability(Integer id, Boolean available) {
        MenuItem m = menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("MenuItem not found: " + id));
        m.setIsAvailable(available);
        return toDto(menuItemRepository.save(m));
    }

    @Override
    public MenuItemResponseDto updatePrice(Integer id, Double price) {
        MenuItem m = menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("MenuItem not found: " + id));
        m.setPrice(price);
        return toDto(menuItemRepository.save(m));
    }
}
