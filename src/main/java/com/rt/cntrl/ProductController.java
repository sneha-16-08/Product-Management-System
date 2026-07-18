package com.rt.cntrl;

import java.util.List;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rt.dto.ProductRequestDto;
import com.rt.dto.ProductResponseDto;
import com.rt.service.ProductService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProductController {


    private final ProductService productService;


    
    @PostMapping
    public ResponseEntity<ProductResponseDto> addProduct(
    		@Valid@RequestBody ProductRequestDto productRequestDto) {

        ProductResponseDto response = productService.addProduct(productRequestDto);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }



    
    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> getAllProducts() {

        List<ProductResponseDto> products = productService.getAllProducts();

        return new ResponseEntity<>(products, HttpStatus.OK);
    }



    // Get Product By ID
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDto> getProductById(
            @PathVariable Long id) {


        ProductResponseDto product = productService.getProductById(id);

        return new ResponseEntity<>(product, HttpStatus.OK);
    }



    // Update Product
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDto> updateProduct(
            @PathVariable Long id,
            @RequestBody ProductRequestDto productRequestDto) {


        ProductResponseDto updatedProduct =
                productService.updateProduct(id, productRequestDto);


        return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
    }



    // Delete Product
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(
            @PathVariable Long id) {


        productService.deleteProduct(id);

        return new ResponseEntity<>(
                "Product deleted successfully",
                HttpStatus.OK
        );
    }

}