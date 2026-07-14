package com.staynest.repository;

import com.staynest.entity.MenuItem;
import com.staynest.enums.MenuCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MenuItemRepository extends JpaRepository<MenuItem, Integer> {
    List<MenuItem> findByCategory(MenuCategory category);
    List<MenuItem> findByIsAvailable(Boolean isAvailable);
}
