package com.jaicy.dto;

import java.time.LocalDate;

import com.jaicy.entity.Branch;

public class EmployeeRequestDto {
	
	private int id;
	private String name;
	private String email;
	private String phone;
	private String address;
	private String department;
	private String designation;
	private Float salary;
	private LocalDate dob;
	private String gender;
	private LocalDate doj;
	private Branch branch;
	private boolean isFlag;
	
	public EmployeeRequestDto() {}
	
	public EmployeeRequestDto(int id, String name, String email, String phone, String address, String department,
			String designation, Float salary, LocalDate dob, String gender, LocalDate doj, Branch branch,
			boolean isFlag) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.address = address;
		this.department = department;
		this.designation = designation;
		this.salary = salary;
		this.dob = dob;
		this.gender = gender;
		this.doj = doj;
		this.branch = branch;
		this.isFlag = isFlag;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public Float getSalary() {
		return salary;
	}

	public void setSalary(Float salary) {
		this.salary = salary;
	}

	public LocalDate getDob() {
		return dob;
	}

	public void setDob(LocalDate dob) {
		this.dob = dob;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public LocalDate getDoj() {
		return doj;
	}

	public void setDoj(LocalDate doj) {
		this.doj = doj;
	}

	public Branch getBranch() {
		return branch;
	}

	public void setBranch(Branch branch) {
		this.branch = branch;
	}

	public boolean getIsFlag() {
		return isFlag;
	}

	public void setIsFlag(boolean isFlag) {
		this.isFlag = isFlag;
	}

	@Override
	public String toString() {
		return "EmployeeRequestDto [id=" + id + ", name=" + name + ", email=" + email + ", phone=" + phone
				+ ", address=" + address + ", department=" + department + ", designation=" + designation + ", salary="
				+ salary + ", dob=" + dob + ", gender=" + gender + ", doj=" + doj + ", branch=" + branch + ", isFlag="
				+ isFlag + "]";
	}
	
	

}
