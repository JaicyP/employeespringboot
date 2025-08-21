package com.jaicy.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="branch")
public class Branch {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	
	@Column(name="branch_name")
	private String branchName;
	
	@Column(name="location")
	private String location;
	
	@Column(name="manager_name")
	private String managerName;
	
	@Column(name="contact_no")
	private String contactNumber;
	
	@Column(name="email")
	private String email;
	
	@Column(name="established_date")
	private LocalDate establishedDate;
	
	@Column(name="is_active")
	private Boolean isActive;
	
	public Branch() {}
	
	public Branch(int id, String branchName, String location, String managerName, String contactNumber, String email,
			LocalDate establishedDate, Boolean isActive) {
		super();
		this.id = id;
		this.branchName = branchName;
		this.location = location;
		this.managerName = managerName;
		this.contactNumber = contactNumber;
		this.email = email;
		this.establishedDate = establishedDate;
		this.isActive = isActive;
	}
	
	public Branch(String branchName, String location, String managerName, String contactNumber, String email,
			LocalDate establishedDate, Boolean isActive) {
		super();
		this.branchName = branchName;
		this.location = location;
		this.managerName = managerName;
		this.contactNumber = contactNumber;
		this.email = email;
		this.establishedDate = establishedDate;
		this.isActive = isActive;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getManagerName() {
		return managerName;
	}

	public void setManagerName(String managerName) {
		this.managerName = managerName;
	}

	public String getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public LocalDate getEstablishedDate() {
		return establishedDate;
	}

	public void setEstablishedDate(LocalDate establishedDate) {
		this.establishedDate = establishedDate;
	}

	public Boolean getIsActive() {
		return isActive;
	}

	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}

	@Override
	public String toString() {
		return "Branch [id=" + id + ", branchName=" + branchName + ", location=" + location + ", managerName="
				+ managerName + ", contactNumber=" + contactNumber + ", email=" + email + ", establishedDate="
				+ establishedDate + ", isActive=" + isActive + "]";
	}
	
	

}
