package com.example.Dining.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Dining.model.User;
import com.example.Dining.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/create")
    public String createProfile(@RequestBody User user){
        return userService.createProfile(user);

        
    }

    @PutMapping("/update/{displayName}")
    public String updateProfile(@PathVariable String displayName ,@RequestBody User user) throws Exception{
        return userService.updateProfile(displayName,user);
    }

    @GetMapping("/getByUserName/{userName}")
    public User findByUserName(@PathVariable String userName) throws Exception{
        return userService.findByUserName(userName);
    }
    
}
