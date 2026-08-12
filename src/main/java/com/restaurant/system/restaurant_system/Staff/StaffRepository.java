
package com.restaurant.system.restaurant_system.Staff;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StaffRepository extends JpaRepository<Staff, String> {
    Staff findByStaffIdAndRolePassword(String staffId, String rolePassword);
    }


