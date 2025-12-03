package com.buntyEcom_BE.buntyEcom_BE.dto.productDto;

import com.buntyEcom_BE.buntyEcom_BE.dto.categoryDto.CategoryListDTO;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class ProductResponseDTO {
    private Long id;
    private String name;
    private String description;

    private BigDecimal price;
    private Integer quantity;

    // Multiple images
    private List<String> imageUrls;

    // Thumbnail image
    private String thumbnailUrl;

    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Nested category response
    private CategoryListDTO category;
}
