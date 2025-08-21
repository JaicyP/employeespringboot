package com.jaicy.service;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;


import com.jaicy.dao.BranchDao;
import com.jaicy.entity.Branch;

@Service
public class BranchServiceImpl implements BranchService {
	
	 @Autowired
	 BranchDao branchDao;
	
	public Branch registerBranch(Branch branch) {
		return branchDao.save(branch);
	}
	
	public List<Branch> registerMoreBranch(List<Branch> branches){
		return (List<Branch>) branchDao.saveAll(branches);
	}
	
	public Branch updateBranch(Branch branch,int i) {
		Branch b=branchDao.findById(i).get();
		if(Objects.nonNull(branch.getBranchName())&&!"".equals(branch.getBranchName())) {
			b.setBranchName(branch.getBranchName());
		}
		if(Objects.nonNull(branch.getLocation())&&!"".equals(branch.getLocation())) {
			b.setLocation(branch.getLocation());
		}
		if(Objects.nonNull(branch.getManagerName())&&!"".equals(branch.getManagerName())) {
			b.setManagerName(branch.getManagerName());
		}
		if(Objects.nonNull(branch.getContactNumber())&&!"".equals(branch.getContactNumber())) {
			b.setContactNumber(branch.getContactNumber());
		}
		if(Objects.nonNull(branch.getEmail())&&!"".equals(branch.getEmail())) {
			b.setEmail(branch.getEmail());
		}
		if(Objects.nonNull(branch.getEstablishedDate())&&!"".equals(branch.getEstablishedDate())) {
			b.setEstablishedDate(branch.getEstablishedDate());
		}
		if(Objects.nonNull(branch.getIsActive())&&!"".equals(branch.getIsActive())) {
			b.setIsActive(branch.getIsActive());
		}
		return branchDao.save(branch);
	}
	
	public Branch getBranchById(int i) {
	    return branchDao.findById(i).get();
	}
	
	public void deleteBranch(int i) {
		branchDao.deleteById(i);
	}
	
	public List<Branch> getAll(){
		return (List<Branch>) branchDao.findAll();
	}

}
