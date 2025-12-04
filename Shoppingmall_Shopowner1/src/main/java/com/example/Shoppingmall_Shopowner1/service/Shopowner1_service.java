package com.example.Shoppingmall_Shopowner1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Shoppingmall_Shopowner1.entity.Shopowner1_entity;
import com.example.Shoppingmall_Shopowner1.repository.Shopowner1_repo;

@Service
public class Shopowner1_service {
	
	@Autowired
	public Shopowner1_repo sr;
	
	// create 
	
	public Shopowner1_entity registerstudent(Shopowner1_entity s) {
		return sr.save(s);
	}
	
	// read
	
	public List<Shopowner1_entity> getstudents(){
		return (List<Shopowner1_entity>) sr.findAll();
	}
	
	//delete
	
	public void deletestudent(Integer id) {
		sr.deleteById(id);
	}

}
