package com.vignesh.springboot.Serivce;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vignesh.springboot.Entity.Employee;
import com.vignesh.springboot.Repository.EmployeeRepository;


@Service
public class EmployeeServiceImpl implements EmployeeSerive {
	
	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public Employee saveEmp(Employee employee) {
		return employeeRepository.save(employee);
	}

	@Override 
	public Employee updateEmp(Employee employee) {
		return employeeRepository.save(employee);
	}

	@Override
	public Employee findById(long id) {
		return employeeRepository.findById(id).get();
	}

	@Override
	public List<Employee> fetchAll() {
		return employeeRepository.findAll();
	}

	@Override
	public void delete(Employee employee) {
		employeeRepository.delete(employee);
	}

}
