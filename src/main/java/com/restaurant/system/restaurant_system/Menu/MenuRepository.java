package com.restaurant.system.restaurant_system.Menu;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface MenuRepository extends JpaRepository<Menu, Integer> {
    @Query("SELECT m FROM Menu m WHERE (:category IS NULL OR m.Category = :category) " +
            "AND (:mealType IS NULL OR m.MealType = :mealType) " +
            "AND (:maxPrice IS NULL OR m.Price <= :maxPrice)")
    List<Menu> findByCategoryAndMealTypeAndPriceLessThanEqual(
            @Param("category") String category,
            @Param("mealType") String mealType,
            @Param("maxPrice") BigDecimal maxPrice);
}

