package com.purchases.collectivepurchases.repository;

import com.purchases.collectivepurchases.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findByIsActiveTrue();
    List<Category> findByParentCategoryId(Long parentCategoryId);
}