package com.purchases.collectivepurchases.repository;

import com.purchases.collectivepurchases.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    List<OrderItem> findByGroupId(Long groupId);
    List<OrderItem> findByUserId(Long userId);
    List<OrderItem> findByGroupIdAndUserId(Long groupId, Long userId);
}