package com.restaurant.system.restaurant_system.RestaurantTables;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
    @RequestMapping("/api/v1/tables")
    public class RestaurantTableController {

        @Autowired
        private RestaurantTableService restaurantTableService;

        @GetMapping
        public List<RestaurantTable> getAllTables() {
            return restaurantTableService.getAllTables();
        }

        @GetMapping("/{tableNO}")
        public ResponseEntity<RestaurantTable> getTableById(@PathVariable int tableNO) {
            RestaurantTable table = restaurantTableService.getTableById(tableNO);
            return table != null ? ResponseEntity.ok(table) : ResponseEntity.notFound().build();
        }

        @PostMapping
        public RestaurantTable addTable(@RequestBody RestaurantTable table) {
            return restaurantTableService.addTable(table);
        }

        @PutMapping("/{tableNO}")
        public ResponseEntity<RestaurantTable> updateTable(@PathVariable int tableNO, @RequestBody RestaurantTable table) {
            table.setTableNO(tableNO);
            restaurantTableService.updateTable(table);
            return ResponseEntity.ok(table);
        }

        @DeleteMapping("/{tableNO}")
        public ResponseEntity<Void> deleteTable(@PathVariable int tableNO) {
            restaurantTableService.deleteTable(tableNO);
            return ResponseEntity.noContent().build();
        }
}
