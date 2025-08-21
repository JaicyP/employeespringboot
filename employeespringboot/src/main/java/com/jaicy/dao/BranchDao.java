package com.jaicy.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.jaicy.entity.Branch;

@Repository
public interface BranchDao extends CrudRepository<Branch,Integer>{

}
