package com.jaicy.controller;


import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jaicy.entity.Employee;
import com.jaicy.service.EmployeeServiceImp;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/employee")
@PropertySource(value="classpath:email.properties")
//@CrossOrigin("*")   // We Config Cors origin Globally to access all Controller API
public class EmployeeController {
	
	@Autowired
	EmployeeServiceImp employeeService;
	
	@Autowired
	private Environment env;
	
	@GetMapping("/test")
    public String testPage() {
        return "test";  
    }
	
	@GetMapping(value="/getHRemail", produces="application/json")
	public String getHRemail() {
		
		return env.getProperty("HR_mail");
	}
	/*@PostMapping(consumes="application/json) this is the content negotiation 
	 * when you want only to accept the json data
	 */
	@PostMapping
	public Employee registerEmployee(@RequestBody Employee e) {
		Employee emp=employeeService.registerEmployee(e);
		return emp;
	}
	
	@PostMapping("/addAll")
	@Tag(name="Add Employee", description="Register Employee with Branch")  // This is for swagger
	@Operation(summary="Register-Employee" , description ="Adding Employee information in database")
	public List<Employee> registerMoreEmployees(@RequestBody List<Employee> e){
		List<Employee> emp=employeeService.registerMoreEmployees(e);
		return emp;
		
	}
	
	@PutMapping("/update/{id}")
	public Employee updateEmployee(@PathVariable("id") int i,@RequestBody Employee e) {
	    
		return employeeService.updateEmployee(i,e);
	}
	
/*	@GetMapping(value="/{id}",produces="application/json")   this is content negotiation when you want 
	to receive data only in the json format then use produces by default you can get both xml/json format */
	@GetMapping("/{id}")
	public Employee getEmployeeById(@PathVariable("id") int i) {
		
		return employeeService.getEmployeeById(i);
		
	}
	
	@DeleteMapping("/delete/{id}")
	public void deleteEmployee(@PathVariable("id") int i) {
		employeeService.deleteEmployee(i);
	}
	
	
	@GetMapping
	public List<Employee> getAll(){
		return employeeService.getAll();
	}
	
	@GetMapping("/totalCount")
	public long getTotalEmployeeCount() {
		return employeeService.getTotalEmployeeCount() ;
	}
	
	@GetMapping("/name")
	public List<Employee> getEmployeeByName(@RequestParam String name) {
		return employeeService.getEmployeeByName(name);
	}
	
	@GetMapping("/department")
	public List<Employee> getEmployeesByDepartment(@RequestParam String department){
		return employeeService.getEmployeesByDepartment(department);
	}
	@GetMapping("/salary")
	public List<Employee> getEmployeeBySalary(@RequestParam Float salary){
		return employeeService.getEmployeeBySalary(salary);
	}
	@GetMapping("/doj")
	public List<Employee> getEmployeeByDojAfter(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate doj){
		return employeeService.getEmployeeByDojAfter(doj);
	}
    @GetMapping("/countInDepartment")
	public long countEmployeesInDepartment(@RequestParam String department) {
		return employeeService.countEmployeesInDepartment(department);
	}
    @GetMapping("/averageSalaryInDepartment")
    public List<Object[]> getAverageSalaryByDepartment() {
    	return employeeService.getAverageSalaryByDepartment();
    }
    @GetMapping("/employeesWithSpecifiedDesignation")
    public List<Employee> employeesWithSpecifiedDesignation(@RequestParam("roles") List<String> roles) {
    	return employeeService.employeesWithSpecifiedDesignation(roles); 
    }
	
}
