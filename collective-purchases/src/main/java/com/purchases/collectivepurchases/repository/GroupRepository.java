package com.purchases.collectivepurchases.repository;

import com.purchases.collectivepurchases.entity.Group;
import com.purchases.collectivepurchases.entity.Group.GroupStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GroupRepository extends JpaRepository<Group, Long> {
    List<Group> findByInitiatorId(Long initiatorId);
    List<Group> findByStatus(GroupStatus status);
}