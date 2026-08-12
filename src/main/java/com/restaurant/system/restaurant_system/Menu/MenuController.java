package com.restaurant.system.restaurant_system.Menu;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/menu")
public class MenuController {
    private final MenuService menuService;

 @Autowired
    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @GetMapping
    public String menuList(Model model) {
        model.addAttribute("menuItems", menuService.getAllMenuItems());
        return "menu";
    }

    @GetMapping("/add")
    public String addMenuForm(Model model) {
        model.addAttribute("menuItem", new Menu());
        return "menu-form";
    }

    @GetMapping("/edit/{ItemID}")
    public String editMenuForm(@PathVariable int ItemID, Model model) {
        Menu menuItem = menuService.getMenuItemById(ItemID); // Create a getMenuItemById method in the service
        model.addAttribute("menuItem", menuItem);
        return "menu-form";
    }
    @PostMapping("/add")
    public String addMenu(@ModelAttribute Menu menuItem) {
        menuService.addMenuItem(menuItem);
        return "redirect:/menu";
    }

    @PostMapping("/update/{ItemID}")
    public String updateMenu(@PathVariable int ItemID, @ModelAttribute Menu menuItem) {
        menuService.updateMenuItem(ItemID, menuItem);
        return "redirect:/menu";
    }

    @PostMapping("/delete/{ItemID}")
    public String deleteMenu(@PathVariable int ItemID) {
        menuService.deleteMenuItem(ItemID);
        return "redirect:/menu";
    }
}