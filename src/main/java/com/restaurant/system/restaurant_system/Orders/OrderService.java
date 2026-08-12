package com.restaurant.system.restaurant_system.Orders;

import com.restaurant.system.restaurant_system.Menu.Menu;
import com.restaurant.system.restaurant_system.Menu.MenuRepository;
import com.restaurant.system.restaurant_system.RestaurantTables.RestaurantTable;
import com.restaurant.system.restaurant_system.RestaurantTables.RestaurantTableRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Collections;
import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrdersRepository orderRepository;
    @Autowired
    private MenuRepository menuRepository;
    @Autowired
    private RestaurantTableRepository restaurantTableRepository;

    public String placeOrder(@ModelAttribute("order") Order order,
                             @RequestParam("orderType") String orderType,
                             @RequestParam(required = false) String address,
                             @RequestParam(required = false) Integer tableNo) {
        if ("Delivery".equals(orderType)) {
            order.setDeliveryAddress(address);
            order.setRestaurantTable(null); // No table associated with delivery
        } else if ("Dining In".equals(orderType)) {
            if (tableNo != null) {
                RestaurantTable table = restaurantTableRepository.findById(tableNo)
                        .orElseThrow(() -> new IllegalArgumentException("Invalid table number: " + tableNo));
                order.setRestaurantTable(table);
            }
            order.setDeliveryAddress(null); // No address for dining in
        }
        order.setOStatus("Pending");
        orderRepository.save(order);
        return "redirect:/success"; // Redirect to a success page
    }

   public void placeOrder(int itemId) {
        // Find the menu item by ID
        Menu menuItem = menuRepository.findById(itemId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid menu item ID: " + itemId));

        // Create a new order
        Order order = new Order();
        order.setOrderedItems(menuItem.getItemName());
        order.setDeliveryAddress("On-site"); // Placeholder: replace with dynamic address if available
        order.setOStatus("Pending");

        // Save the order
        orderRepository.save(order);
    }
    public void placeDiningOrder(int itemId, String itemName, int tableNo) {
        Menu menuItem = menuRepository.findById(itemId)
                .orElseThrow(() -> new IllegalArgumentException("Menu item not found with ID: " + itemId));

        RestaurantTable table = restaurantTableRepository.findById(tableNo)
                .orElseThrow(() -> new IllegalArgumentException("Table not found with number: " + tableNo));
        Order order = new Order();
        order.setOrderedItems(itemName);
        order.setRestaurantTable(table);
        order.setDeliveryAddress(null); // No delivery for dining in
        order.setOStatus("Pending");
        orderRepository.save(order);
    }

    public void placeDeliveryOrder(int itemId, String itemName, String customerName, String deliveryAddress) {
        Menu menuItem = menuRepository.findById(itemId)
                .orElseThrow(() -> new IllegalArgumentException("Menu item not found with ID: " + itemId));
        Order order = new Order();
        order.setOrderedItems(itemName);
        order.setRestaurantTable(null); // No table number for delivery
        order.setDeliveryAddress(deliveryAddress + " (Name: " + customerName + ")");
        order.setOStatus("Pending");
        orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(int orderID) {
        return orderRepository.findById(orderID).orElse(null);
    }

    public Order addOrder(Order order) {
        return orderRepository.save(order);
    }

    public void updateOrder(Order order) {
        orderRepository.save(order);
    }

    public void deleteOrder(int orderID) {
        orderRepository.deleteById(orderID);
    }

    }


