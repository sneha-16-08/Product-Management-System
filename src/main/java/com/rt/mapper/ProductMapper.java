package com.rt.mapper;

import com.rt.dto.ProductRequestDto;
import com.rt.dto.ProductResponseDto;
import com.rt.entity.Product;

public class ProductMapper {


   
    public static Product toEntity(ProductRequestDto dto) {

        Product product = new Product();

        product.setProductName(dto.getProductName());
        product.setCategory(dto.getCategory());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());

        return product;
    }


    
    public static ProductResponseDto toResponseDto(Product product) {

        ProductResponseDto dto = new ProductResponseDto();

        dto.setProductId(product.getProductId());
        dto.setProductName(product.getProductName());
        dto.setCategory(product.getCategory());
        dto.setPrice(product.getPrice());
        dto.setQuantity(product.getQuantity());

        return dto;
    }
}