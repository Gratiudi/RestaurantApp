package com.restaurant.system.restaurant_system.RestaurantTables;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantTableService {
    @Autowired
    private RestaurantTableRepository restaurantTableRepository;
    public List<RestaurantTable> getAllTables() {
        return restaurantTableRepository.findAll();
    }

    public RestaurantTable getTableById(int tableNO) {
        return restaurantTableRepository.findById(tableNO).orElse(null);
    }

    public RestaurantTable addTable(RestaurantTable table) {
        return restaurantTableRepository.save(table);
    }

    public void updateTable(RestaurantTable table) {
        restaurantTableRepository.save(table);
    }

    public void deleteTable(int tableNO) {
        restaurantTableRepository.deleteById(tableNO);
    }
}
