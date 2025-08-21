package com.jaicy.service;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.jaicy.entity.Branch;

@Repository
public interface BranchService {
	
	public Branch registerBranch(Branch branch);
	
	public List<Branch> registerMoreBranch(List<Branch> branches);
	
	public Branch updateBranch(Branch branch,int i);
	
	public Branch getBranchById(int i);
	
	public void deleteBranch(int i);
	
	public List<Branch> getAll();

}
