
package com.example.employee.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.employee.Model.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Long> {


}