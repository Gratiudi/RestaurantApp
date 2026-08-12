package com.restaurant.system.restaurant_system.RestaurantTables;

import jakarta.persistence.*;

@Entity
@Table(name = "RestaurantTables")
public class RestaurantTable {
    @Id
    private int tableNO;

    @Column(name = "IsAvailable", nullable = false)
    private boolean isAvailable;

    // Getters and Setters
    public int getTableNO() {
        return tableNO;
    }

    public void setTableNO(int tableNO) {
        this.tableNO = tableNO;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}

