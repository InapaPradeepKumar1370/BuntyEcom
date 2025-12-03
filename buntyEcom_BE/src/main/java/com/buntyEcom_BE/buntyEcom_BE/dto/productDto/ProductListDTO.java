package com.buntyEcom_BE.buntyEcom_BE.dto.productDto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductListDTO {
    private Long id;
    private String name;
    private BigDecimal price;

    // Thumbnail for list views
    private String thumbnailUrl;

    // Category Name only
    private String categoryName;
}
