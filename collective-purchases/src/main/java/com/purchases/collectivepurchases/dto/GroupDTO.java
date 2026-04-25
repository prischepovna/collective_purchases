package com.purchases.collectivepurchases.dto;

import com.purchases.collectivepurchases.entity.Group.GroupStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class GroupDTO {

    private Long id;
    private String title;
    private String description;
    private Integer minParticipants;
    private Integer currentParticipants;
    private GroupStatus status;
    private LocalDateTime deadline;
    private LocalDateTime createdAt;
    private BigDecimal discountPercent;
    private UserShortDTO initiator;
    private List<ProductShortDTO> products;
}