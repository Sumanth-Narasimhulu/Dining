package com.example.Dining.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Dining.model.DiningReview;
import com.example.Dining.model.ReviewStatus;
import com.example.Dining.repository.ReviewRepository;

@Service
public class AdminService {

    @Autowired
    private ReviewRepository reviewRepository;

    public List<DiningReview> findAllReviews() {
        // Find only reviews with PENDING status
        List<DiningReview> pendingReviews = reviewRepository.findByStatus(ReviewStatus.PENDING);

        // Set each to ACCEPTED and save
        for (DiningReview review : pendingReviews) {
            review.setStatus(ReviewStatus.ACCEPTED);
            reviewRepository.save(review);
        }

        // Return all reviews (updated list)
        return reviewRepository.findAll();
    }
}
