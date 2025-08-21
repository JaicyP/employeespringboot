package com.jaicy.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.jaicy.entity.Employee;

@Repository
public interface EmployeeService {
	
	public Employee registerEmployee(Employee e);
	
	public Employee updateEmployee(int i,Employee e);
	
	public List<Employee> registerMoreEmployees(List<Employee> emp);
	
	public void deleteEmployee(int i) ;
	
	public Employee getEmployeeById(int i);
	
	public List<Employee> getAll();
	
	public long getTotalEmployeeCount();
	
	public List<Employee> getEmployeeByName(String name);
	
	public List<Employee> getEmployeesByDepartment(String department);
	
	public List<Employee> getEmployeeBySalary(Float salary);
	
	public List<Employee> getEmployeeByDojAfter(LocalDate doj);
	
	public long countEmployeesInDepartment(String department);
	
	public List<Object[]> getAverageSalaryByDepartment();
	
	public List<Employee> employeesWithSpecifiedDesignation(List<String> roles);

}
