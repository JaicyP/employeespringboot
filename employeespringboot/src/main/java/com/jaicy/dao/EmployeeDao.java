package com.jaicy.dao;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.jaicy.entity.Employee;

@Repository
public interface EmployeeDao extends CrudRepository<Employee, Integer> {
	
	public List<Employee> findByName(String name);

	public List<Employee> findByDepartment(String department);
	
	public List<Employee> findBySalaryGreaterThan(Float salary);
	
	public List<Employee> findByDojAfter(LocalDate doj);
	
	@Query("select count(e) from Employee e where e.department=:department")
	public long EmployeeCountInDepartment(String department);
	
	@Query("select e.department,avg(e.salary) from Employee e group by e.department")
	public List<Object[]> getAverageSalaryByDepartment();
    
	
	public List<Employee> findByDesignationIn(List<String> roles);

}
