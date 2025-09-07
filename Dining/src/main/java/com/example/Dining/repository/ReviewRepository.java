package com.example.Dining.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.Dining.model.DiningReview;
import com.example.Dining.model.ReviewStatus;

@Repository
public interface ReviewRepository extends JpaRepository<DiningReview, Long> {

    @Query("SELECT r FROM DiningReview r WHERE r.status = :status")
    List<DiningReview> findByStatus(@Param("status") ReviewStatus status);
}
