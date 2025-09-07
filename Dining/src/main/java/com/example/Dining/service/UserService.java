package com.example.Dining.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Dining.model.User;
import com.example.Dining.repository.UserRepository;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepo;

    public String createProfile(User user){
        if(userRepo.existsByName(user.getName())){
            throw new IllegalArgumentException("Username already exist");
        }
        userRepo.save(user);
        return "Success";
        
    }
   public String updateProfile(String displayName, User updatedUser) {
        
        User existingUser = userRepo.findById(displayName)
                .orElseThrow(() -> new RuntimeException("User not found"));

        
        if (!existingUser.getName().equals(updatedUser.getName())) {
            throw new IllegalArgumentException("Display name cannot be changed");
        }

        
        existingUser.setCity(updatedUser.getCity());
        existingUser.setState(updatedUser.getState());
        existingUser.setZipcode(updatedUser.getZipcode());
        existingUser.setIsPeanutAllergy(updatedUser.getIsPeanutAllergy());
        existingUser.setEggAllergy(updatedUser.getEggAllergy());
        existingUser.setDairyAllergy(updatedUser.getDairyAllergy());

        
        return "Success";
    }

    public User findByUserName(String userName) throws Exception{
        Optional<User>optionalUser = userRepo.findById(userName);
        if(!optionalUser.isPresent()){
            throw new Exception("user not found");
        }
        return optionalUser.get();
    }
    
}
