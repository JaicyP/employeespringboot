package com.jaicy.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.jaicy.dao.BranchDao;
import com.jaicy.dao.EmployeeDao;
import com.jaicy.entity.Branch;
import com.jaicy.entity.Employee;

@Service
public class EmployeeServiceImp implements EmployeeService{
	
	@Autowired
	EmployeeDao employeeDao;
	
	@Autowired
	BranchDao branchDao;
	
	public Employee registerEmployee(Employee e) {
		Branch b=branchDao.findById(e.getBranch().getId()).get();
		e.setBranch(b);
		return employeeDao.save(e);
	}
	
	public Employee updateEmployee(int i,Employee e) {
		Employee emp=employeeDao.findById(i).get();
		if(Objects.nonNull(e.getAddress())&&(!"".equals(e.getAddress()))) {
			emp.setAddress(e.getAddress());
		}
		if(Objects.nonNull(e.getDepartment())&&(!"".equals(e.getDepartment()))){
			emp.setDepartment(e.getDepartment());
		}
		if(Objects.nonNull(e.getDesignation())&&(!"".equals(e.getDesignation()))) {
			emp.setDesignation(e.getDesignation());
		}
		if(Objects.nonNull(e.getDob())&&(!"".equals(e.getDob()))) {
			emp.setDob(e.getDob());
		}
		if(Objects.nonNull(e.getDoj())&&(!"".equals(e.getDoj()))) {
			emp.setDoj(e.getDoj());
		}
		if(Objects.nonNull(e.getEmail())&&(!"".equals(e.getEmail()))){
			emp.setEmail(e.getEmail());
		}
		if(Objects.nonNull(e.getGender())&&(!"".equals(e.getGender()))) {
			emp.setGender(e.getGender());
		}
		if(Objects.nonNull(e.getName())&&(!"".equals(e.getName()))) {
			emp.setName(e.getName());
		}
		if(Objects.nonNull(e.getPhone())&&(!"".equals(e.getPhone()))) {
			emp.setPhone(e.getPhone());
		}
		if(Objects.nonNull(e.getSalary())&&(!"".equals(e.getSalary()))){
			emp.setSalary(e.getSalary());
		}
		return employeeDao.save(e);
	}
	
	public List<Employee> registerMoreEmployees(List<Employee> emp){
		return (List<Employee>) employeeDao.saveAll(emp);
	}
	
	public void deleteEmployee(int i) {
		employeeDao.deleteById(i);
	}
	
	public Employee getEmployeeById(int i) {
		Optional<Employee> opt=employeeDao.findById(i);
		if(opt.isPresent()) {
			return opt.get();
		}
		return null;
	}
	
	public List<Employee> getAll(){
		return (List<Employee>) employeeDao.findAll();
	}
	
	public long getTotalEmployeeCount() {
		return employeeDao.count();
	}
	
	public List<Employee> getEmployeeByName(String name) {
		return employeeDao.findByName(name);
	}
	
	public List<Employee> getEmployeesByDepartment(String department){
		return employeeDao.findByDepartment(department);
	}
	
	public List<Employee> getEmployeeBySalary(Float salary){
		return employeeDao.findBySalaryGreaterThan(salary);
	}
	
	public List<Employee> getEmployeeByDojAfter(LocalDate doj){
		return employeeDao.findByDojAfter(doj);
	}
	 
	public long countEmployeesInDepartment(String department) {
		return employeeDao.EmployeeCountInDepartment(department);
	}
	
	public List<Object[]> getAverageSalaryByDepartment() {
		return employeeDao.getAverageSalaryByDepartment();
	}
	
    public List<Employee> employeesWithSpecifiedDesignation(List<String> roles) {
    	return employeeDao.findByDesignationIn(roles);
    }

}
