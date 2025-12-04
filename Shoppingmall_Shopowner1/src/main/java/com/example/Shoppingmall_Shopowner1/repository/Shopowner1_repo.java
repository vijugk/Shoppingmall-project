package com.example.Shoppingmall_Shopowner1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Shoppingmall_Shopowner1.entity.Shopowner1_entity;

@Repository
public interface Shopowner1_repo extends JpaRepository<Shopowner1_entity , Integer>{

}

