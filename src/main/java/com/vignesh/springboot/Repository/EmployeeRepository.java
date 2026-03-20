package com.vignesh.springboot.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vignesh.springboot.Entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
