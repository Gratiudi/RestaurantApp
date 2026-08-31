package com.restaurant.system.restaurant_system;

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
	CommandLineRunner commandLineRunner(StaffRepository staffRepository, RestaurantTableRepository restaurantTableRepository) {
		return args -> {
			if (staffRepository.count() == 0) {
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
		};
	}
}
