package com.example.Dining.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "customers")
public class User {
    @Id
    String name;
    String city;
    String state;
    String zipcode;
    Boolean isPeanutAllergy;
    Boolean eggAllergy;
    Boolean dairyAllergy;
    
}
