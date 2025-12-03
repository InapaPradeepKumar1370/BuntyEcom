package com.buntyEcom_BE.buntyEcom_BE.dto.categoryDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CategoryRequestDTO {

    @NotBlank(message = "Category name is required")
    @Size(min = 2, max = 100, message = "Category name must be 2–100 characters")
    private String name;

    @Size(max = 255, message = "Description can be max 255 characters")
    private String description;
}
