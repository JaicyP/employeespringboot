package com.jaicy.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.jaicy.entity.Branch;
import com.jaicy.entity.Employee;
import com.jaicy.service.BranchServiceImpl;

@RestController
@RequestMapping("/branch")
public class BranchController {
	
	@Autowired
	BranchServiceImpl branchService;
	
	@GetMapping("/test")
	public String branchTest() {
		return "Branch Api hit";
	}
	
	@PostMapping
	public Branch registerBranch(@RequestBody Branch branch) {
		return branchService.registerBranch(branch);
	}
	
	@PostMapping("/addAll")
	public List<Branch> registerMoreBranch(@RequestBody List<Branch> branches){
		return branchService.registerMoreBranch(branches);
	}
	
	@PutMapping("/update/{id}")
	public Branch updateBranch(@RequestBody Branch branch,@PathVariable("id") int i) {
		return branchService.updateBranch(branch, i);
	}
	
	@GetMapping("/{id}")
	public Branch getBranchById(@PathVariable("id") int i) {
		
		return branchService.getBranchById(i);
		
	}
	
	@DeleteMapping("/delete/{id}")
	public void deleteBranch(@PathVariable("id") int i) {
		branchService.deleteBranch(i);
	}
	
	
	@GetMapping
	public List<Branch> getAll(){
		return branchService.getAll();
	}
	

}
