package com.rt.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.rt.dto.ProductRequestDto;
import com.rt.dto.ProductResponseDto;
import com.rt.entity.Product;
import com.rt.exception.ProductNotFoundException;
import com.rt.mapper.ProductMapper;
import com.rt.repository.ProductRepository;
import com.rt.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {


    private final ProductRepository productRepository;


    // Constructor Injection
    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


    @Override
    public ProductResponseDto addProduct(ProductRequestDto productRequestDto) {

        Product product = ProductMapper.toEntity(productRequestDto);

        Product savedProduct = productRepository.save(product);

        return ProductMapper.toResponseDto(savedProduct);
    }


    @Override
    public List<ProductResponseDto> getAllProducts() {

        return productRepository.findAll()
                .stream()
                .map(ProductMapper::toResponseDto)
                .collect(Collectors.toList());
    }


    @Override
    public ProductResponseDto getProductById(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with id : " + id
                        )
                );

        return ProductMapper.toResponseDto(product);
    }



    @Override
    public ProductResponseDto updateProduct(Long id, ProductRequestDto dto) {


        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with id : " + id
                        )
                );


        product.setProductName(dto.getProductName());
        product.setCategory(dto.getCategory());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());


        Product updatedProduct = productRepository.save(product);


        return ProductMapper.toResponseDto(updatedProduct);
    }



    @Override
    public void deleteProduct(Long id) {


        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with id : " + id
                        )
                );


        productRepository.delete(product);
    }

}