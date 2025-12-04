package com.example.Shoppingmall_Shopowner1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Shoppingmall_Shopowner1.entity.Shopowner1_entity;
import com.example.Shoppingmall_Shopowner1.service.Shopowner1_service;

@RestController
@RequestMapping("/shopowner")
@CrossOrigin(origins = "*")
public class Shopowner1_controller {
    
    @Autowired
    public Shopowner1_service ss;
    
    @PostMapping("/add")
    public ResponseEntity<Shopowner1_entity> registershopowner(@RequestBody Shopowner1_entity s) {
        try {
            Shopowner1_entity saved = ss.registerstudent(s);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @GetMapping("/all")
    public ResponseEntity<List<Shopowner1_entity>> getshopowners() {
        try {
            List<Shopowner1_entity> shopowners = ss.getstudents();
            return ResponseEntity.status(HttpStatus.OK).body(shopowners);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteshopowner(@PathVariable("id") Integer id) {
        try {
            ss.deletestudent(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}