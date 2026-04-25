package com.purchases.collectivepurchases.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ReviewDTO {

    @NotNull(message = "ID группы обязателен")
    private Long groupId;

    @NotNull(message = "Рейтинг обязателен")
    @Min(value = 1, message = "Минимальный рейтинг 1")
    @Max(value = 5, message = "Максимальный рейтинг 5")
    private Integer rating;

    private String comment;
}