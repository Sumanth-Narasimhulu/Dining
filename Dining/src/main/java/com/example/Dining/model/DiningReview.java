package com.example.Dining.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class DiningReview {
    @Id
    private Long Id;
    private String name;
    
    private Double peanutScore;
    private Double eggScore;
    private Double dairyScore;
    private String comment;
    @Enumerated(EnumType.STRING) 
    private ReviewStatus status;


    
}
