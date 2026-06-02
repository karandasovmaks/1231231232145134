package com.samsung.postprojectshop.dto;

import com.samsung.postprojectshop.domain.Product;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Builder
public class ProductDtoShort {

    private long id;
    private String name;
    private int cost;

    public static ProductDtoShort toDto(Product product) {
        return ProductDtoShort.builder()
                .id(product.getId())
                .name(product.getName())
                .cost(product.getCost())
                .build();
    }

    public static Product toEntity(ProductDtoShort dto) {
        return Product.builder()
                .id(dto.getId())
                .name(dto.getName())
                .cost(dto.getCost())
                .description("empty")
                .build();
    }
}
