package com.example.Dining.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Dining.model.DiningReview;
import com.example.Dining.service.ReviewService;

@RestController
@RequestMapping("/review")
public class ReviewController {
    @Autowired
    private ReviewService reviewService;


    @PostMapping("/")
    public String saveReview(@RequestBody DiningReview diningReview) throws Exception{

        return reviewService.saveReview(diningReview);

    }

    
}
