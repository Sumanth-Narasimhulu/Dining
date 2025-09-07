package com.example.Dining.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Dining.model.DiningReview;
import com.example.Dining.service.AdminService;

@RestController
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private AdminService adminService;
    @GetMapping("/statusUpdated")
    public List<DiningReview> allDiningReviews(){
        return adminService.findAllReviews();

        
    }


    
}
