package com.restaurant.system.restaurant_system;

import com.restaurant.system.restaurant_system.Orders.Order;
import com.restaurant.system.restaurant_system.Orders.OrdersRepository;
import com.restaurant.system.restaurant_system.RestaurantTables.RestaurantTable;
import com.restaurant.system.restaurant_system.RestaurantTables.RestaurantTableRepository;
import com.restaurant.system.restaurant_system.Staff.Staff;
import com.restaurant.system.restaurant_system.Staff.StaffRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;


@SpringBootApplication
public class RestaurantSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(RestaurantSystemApplication.class, args);
	}
	@Bean
	CommandLineRunner commandLineRunner(StaffRepository staffRepository, RestaurantTableRepository restaurantTableRepository,
										OrdersRepository orderRepository) {
		return args -> {
			if (staffRepository.count() == 0) { // Check if table is empty
				staffRepository.save(new Staff("MGR001", "MGR1234", "Manager"));
				staffRepository.save(new Staff("SRV001", "SVR1234", "Server"));
				staffRepository.save(new Staff("KST001", "KST1234", "KitchenStaff"));
			}
			if (restaurantTableRepository.count() == 0) {
				for (int i = 1; i <= 25; i++) {
					RestaurantTable table = new RestaurantTable();
					table.setTableNO(i);
					table.setAvailable(true);
					restaurantTableRepository.save(table);
				}
			}
			/*RestaurantTable diningInTable = restaurantTableRepository.findById(1).orElse(null);
			if (orderRepository.count() == 0) { // Check if orders table is empty
				Order order1 = new Order();
				order1.setOrderedItems("Pizza, Salad");
				order1.setDeliveryAddress(null); // Dining in (no delivery address)
				order1.setOStatus("Pending");
				order1.setRestaurantTable(diningInTable);
				orderRepository.save(order1);

				Order order2 = new Order();
				order2.setOrderedItems("Burger, Fries");
				order2.setDeliveryAddress("456 Elm St"); // Delivery order
				order2.setOStatus("Pending");
				order2.setRestaurantTable(null); // No table assigned for delivery
				orderRepository.save(order2);
			}*/
		};
	}
}
