package com.purchases.collectivepurchases.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class GroupCreateDTO {

    @NotBlank(message = "Название группы обязательно")
    private String title;

    private String description;

    @NotNull(message = "Минимальное количество участников обязательно")
    @Min(value = 2, message = "Минимум 2 участника для группы")
    private Integer minParticipants;

    private Integer maxParticipants;

    @NotNull(message = "Срок действия группы обязателен")
    private LocalDateTime deadline;

    private List<Long> productIds;
}