package com.restaurant.system.restaurant_system.Orders;

import com.restaurant.system.restaurant_system.Menu.Menu;
import com.restaurant.system.restaurant_system.Menu.MenuRepository;
import com.restaurant.system.restaurant_system.RestaurantTables.RestaurantTable;
import com.restaurant.system.restaurant_system.RestaurantTables.RestaurantTableRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrdersRepository orderRepository;
    @Autowired
    private MenuRepository menuRepository;
    @Autowired
    private RestaurantTableRepository restaurantTableRepository;

    public void placeDiningOrder(int itemId, String itemName, int tableNo) {
        Menu menuItem = menuRepository.findById(itemId)
                .orElseThrow(() -> new IllegalArgumentException("Menu item not found with ID: " + itemId));

        RestaurantTable table = restaurantTableRepository.findById(tableNo)
                .orElseThrow(() -> new IllegalArgumentException("Table not found with number: " + tableNo));
        if (!table.isAvailable()) {
            throw new IllegalArgumentException("Table " + tableNo + " is already occupied.");
        }
        Order order = new Order();
        order.setOrderedItems(menuItem.getItemName());
        order.setRestaurantTable(table);
        order.setDeliveryAddress(null); // No delivery for dining in
        order.setOStatus("Pending");
        orderRepository.save(order);
        table.setAvailable(false);
        restaurantTableRepository.save(table);
    }

    public void placeDeliveryOrder(int itemId, String itemName, String customerName, String deliveryAddress) {
        Menu menuItem = menuRepository.findById(itemId)
                .orElseThrow(() -> new IllegalArgumentException("Menu item not found with ID: " + itemId));
        if (customerName == null || customerName.isBlank() || deliveryAddress == null || deliveryAddress.isBlank()) {
            throw new IllegalArgumentException("Customer name and delivery address are required.");
        }
        Order order = new Order();
        order.setOrderedItems(menuItem.getItemName());
        order.setRestaurantTable(null); // No table number for delivery
        order.setDeliveryAddress(deliveryAddress + " (Name: " + customerName + ")");
        order.setOStatus("Pending");
        orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<Order> getOrdersByStatus(String status) {
        return orderRepository.findByOStatus(status);
    }

    public void updateOrderStatus(int orderId, String status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found with ID: " + orderId));
        order.setOStatus(status);
        orderRepository.save(order);
    }

    public void completeOrder(int orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found with ID: " + orderId));

        if (order.getRestaurantTable() != null) {
            RestaurantTable table = order.getRestaurantTable();
            table.setAvailable(true);
            restaurantTableRepository.save(table);
            order.setOStatus("Served");
        } else {
            order.setOStatus("Delivered");
        }
        orderRepository.save(order);
    }

    public Order getOrderById(int orderID) {
        return orderRepository.findById(orderID).orElse(null);
    }

    public Order addOrder(Order order) {
        if (order.getOrderedItems() == null || order.getOrderedItems().isBlank()) {
            throw new IllegalArgumentException("Order must contain items.");
        }
        return orderRepository.save(order);
    }

    public Order updateOrder(int orderID, Order order) {
        Order existingOrder = orderRepository.findById(orderID)
                .orElseThrow(() -> new IllegalArgumentException("Order not found with ID: " + orderID));
        if (order.getOrderedItems() == null || order.getOrderedItems().isBlank()
                || order.getOStatus() == null || order.getOStatus().isBlank()) {
            throw new IllegalArgumentException("Order items and status are required.");
        }
        existingOrder.setOrderedItems(order.getOrderedItems());
        existingOrder.setDeliveryAddress(order.getDeliveryAddress());
        existingOrder.setOStatus(order.getOStatus());
        if (("Served".equals(order.getOStatus()) || "Delivered".equals(order.getOStatus()))
                && existingOrder.getRestaurantTable() != null) {
            RestaurantTable table = existingOrder.getRestaurantTable();
            table.setAvailable(true);
            restaurantTableRepository.save(table);
        }
        return orderRepository.save(existingOrder);
    }

    public void deleteOrder(int orderID) {
        Order order = orderRepository.findById(orderID)
                .orElseThrow(() -> new IllegalArgumentException("Order not found with ID: " + orderID));
        if (order.getRestaurantTable() != null) {
            RestaurantTable table = order.getRestaurantTable();
            table.setAvailable(true);
            restaurantTableRepository.save(table);
        }
        orderRepository.delete(order);
    }

    }


