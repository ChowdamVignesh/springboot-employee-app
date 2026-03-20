package com.vignesh.springboot.Serivce;

import java.util.List;

import com.vignesh.springboot.Entity.Employee;

public interface EmployeeSerive {

	public Employee saveEmp(Employee employee);
	public Employee updateEmp(Employee employee);
	public Employee findById(long id);
	public List<Employee> fetchAll();
	public void delete(Employee employee);
}
