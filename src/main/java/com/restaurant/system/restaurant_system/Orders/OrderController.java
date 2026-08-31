package com.restaurant.system.restaurant_system.Orders;

import com.restaurant.system.restaurant_system.Menu.Menu;
import com.restaurant.system.restaurant_system.Menu.MenuService;
import com.restaurant.system.restaurant_system.RestaurantTables.RestaurantTableRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;
    @Autowired
    private MenuService menuService;
    @Autowired
    private RestaurantTableRepository restaurantTableRepository;


    public OrderController(MenuService menuService) {
        this.menuService = menuService;
    }
    @GetMapping("/order")
    public String showOrderForm(Model model) {
        model.addAttribute("preference", new Preference());
        return "OrderForm";
    }
    @PostMapping("/select-option")
    public String selectOrderOption(@RequestParam("itemId") int itemId,
                                    @RequestParam("itemName") String itemName,
                                    Model model) {
        model.addAttribute("ItemID", itemId);
        model.addAttribute("ItemName", itemName);
        model.addAttribute("availableTables", restaurantTableRepository.findByIsAvailableTrue());
        return "OrderOption";
    }
    @PostMapping("/place-dining")
    public String placeDiningOrder(@RequestParam("ItemID") int itemId,
                                   @RequestParam("tableNo") int tableNo,
                                   @RequestParam("ItemName") String itemName,
                                   RedirectAttributes redirectAttributes) {
        try {
            orderService.placeDiningOrder(itemId, itemName, tableNo);
            redirectAttributes.addFlashAttribute("message", "Dining order placed successfully.");
        } catch (IllegalArgumentException exception) {
            redirectAttributes.addFlashAttribute("error", exception.getMessage());
        }
        return "redirect:/orders/order";
    }

    @PostMapping("/place-delivery")
    public String placeDeliveryOrder(@RequestParam("ItemID") int itemId,
                                     @RequestParam("customerName") String customerName,
                                     @RequestParam("deliveryAddress") String deliveryAddress,
                                     @RequestParam("ItemName") String itemName,
                                     RedirectAttributes redirectAttributes) {
        try {
            orderService.placeDeliveryOrder(itemId, itemName, customerName, deliveryAddress);
            redirectAttributes.addFlashAttribute("message", "Delivery order placed successfully.");
        } catch (IllegalArgumentException exception) {
            redirectAttributes.addFlashAttribute("error", exception.getMessage());
        }
        return "redirect:/orders/order";
    }

    @PostMapping("/{orderID}/start")
    public String startOrder(@PathVariable int orderID) {
        orderService.updateOrderStatus(orderID, "Preparing");
        return "redirect:/kitchen-dashboard";
    }

    @PostMapping("/{orderID}/ready")
    public String markOrderReady(@PathVariable int orderID) {
        orderService.updateOrderStatus(orderID, "Ready");
        return "redirect:/kitchen-dashboard";
    }

    @PostMapping("/{orderID}/complete")
    public String completeOrder(@PathVariable int orderID) {
        orderService.completeOrder(orderID);
        return "redirect:/server-dashboard";
    }

    @PostMapping("/order")
    public String processPreferences(
            @ModelAttribute("preference") Preference preference,
            Model model) {
        try {
            List<Menu> filteredMenu = menuService.findMenuItemsByPreferences(
                    preference.getCategory(),
                    preference.getMealType(),
                    preference.getMaxPrice()
            );
            model.addAttribute("menuItems", filteredMenu);
            return "FilteredMenu";
        } catch (Exception e) {
            e.printStackTrace(); // Log error details
            model.addAttribute("errorMessage", "An error occurred while processing your request.");
            return "error";
        }
    }
    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{orderID}")
    public ResponseEntity<Order> getOrderById(@PathVariable int orderID) {
        Order order = orderService.getOrderById(orderID);
        return order != null ? ResponseEntity.ok(order) : ResponseEntity.notFound().build();
    }
   // @GetMapping("/success")
    //public String successPage(Model model) {
      //  return "successPage"; // The name of the view to display the success page
    //}


    @PostMapping
    public ResponseEntity<?> addOrder(@RequestBody Order order) {
        if (order.getOrderedItems() == null || order.getOrderedItems().isEmpty()) {
            return ResponseEntity.badRequest().body("Order must contain items.");
        }
        Order savedOrder = orderService.addOrder(order);
        return ResponseEntity.ok(savedOrder);
    }


    @PutMapping("/{orderID}")
    public ResponseEntity<Order> updateOrder(@PathVariable int orderID, @RequestBody Order order) {
        Order updatedOrder = orderService.updateOrder(orderID, order);
        return ResponseEntity.ok(updatedOrder);
    }

    @DeleteMapping("/{orderID}")
    public ResponseEntity<Void> deleteOrder(@PathVariable int orderID) {
        orderService.deleteOrder(orderID);
        return ResponseEntity.noContent().build();
    }
}
