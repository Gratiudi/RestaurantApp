package com.restaurant.system.restaurant_system.Menu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class MenuService {
    private final MenuRepository menuRepository;

    @Autowired
    public MenuService(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    public List<Menu> getAllMenuItems() {
        return menuRepository.findAll();
    }

    public Menu getMenuItemById(int ItemId) {
        return menuRepository.findById(ItemId).orElse(null);
    }

    public void addMenuItem(Menu menuItem) {
        menuRepository.save(menuItem);
    }

    public void updateMenuItem(int id ,Menu menuItem) {
        Menu existingMenu = getMenuItemById(id);
        if (existingMenu != null) {
            existingMenu.setItemName(menuItem.getItemName());
            existingMenu.setCategory(menuItem.getCategory());
            existingMenu.setMealType(menuItem.getMealType());
            existingMenu.setPrice(menuItem.getPrice());
            menuRepository.save(existingMenu);
        }
    }

    public void deleteMenuItem(int ItemId) {
        menuRepository.deleteById(ItemId);
    }
    public List<Menu> findMenuItemsByPreferences(String category, String mealType, Double maxPrice) {
        if (category == null && mealType == null && maxPrice == null) {
            // No preferences provided, return all menu items
            return menuRepository.findAll();
        }

        // Fetch menu items based on provided preferences
        return menuRepository.findByCategoryAndMealTypeAndPriceLessThanEqual(
                category,
                mealType,
                maxPrice != null ? BigDecimal.valueOf(maxPrice) : null);
    }
}
