package com.example.RTS.Repository;

import com.example.RTS.Model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

@org.springframework.stereotype.Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {

}
