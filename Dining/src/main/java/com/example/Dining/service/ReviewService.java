package com.example.Dining.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Dining.model.DiningReview;
import com.example.Dining.repository.ReviewRepository;
import com.example.Dining.repository.UserRepository;

@Service
public class ReviewService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ReviewRepository reviewRepo;

    public String saveReview(DiningReview diningReview) throws Exception {
        if(!userRepository.existsById(diningReview.getName())){
            throw new Exception("User should have account");
        }
        reviewRepo.save(diningReview);
        return "Success";
        
    }
    
    
}
