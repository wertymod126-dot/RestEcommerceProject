package com.advert.restecommerce.category.dto;


import java.time.LocalDateTime;

public record CategoryResponse(
        Long id,
        String name,
        String description
) {
}
