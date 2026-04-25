package com.purchases.collectivepurchases.repository;

import com.purchases.collectivepurchases.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByGroupId(Long groupId);
    List<Review> findByUserId(Long userId);
}