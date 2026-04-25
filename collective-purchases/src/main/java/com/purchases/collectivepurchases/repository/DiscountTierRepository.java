package com.purchases.collectivepurchases.repository;

import com.purchases.collectivepurchases.entity.DiscountTier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DiscountTierRepository extends JpaRepository<DiscountTier, Long> {
    List<DiscountTier> findByGroupIdOrderByMinParticipantsAsc(Long groupId);
}