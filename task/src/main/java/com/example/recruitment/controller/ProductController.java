package com.example.recruitment.controller;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.example.recruitment.dto.GetAllProductsDto;
import com.example.recruitment.records.product.DeleteProductRecord;
import com.example.recruitment.records.product.ProductRecord;
import com.example.recruitment.records.product.UpdateProductRecord;
import com.example.recruitment.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/product")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<List<GetAllProductsDto>> getAllProducts(){
        List<GetAllProductsDto> products = this.productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{query}")
    public ResponseEntity<List<GetAllProductsDto>> searchProducts(@PathVariable String query){
        List<GetAllProductsDto> products = this.productService.searchProducts(query);
        return ResponseEntity.ok(products);
    }

    @PostMapping
    public ResponseEntity<Void> addProduct(@RequestBody @Valid ProductRecord productRecord){
        UUID id = this.productService.addProduct(productRecord);

        URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(id)
            .toUri();

        return ResponseEntity.created(location).build();
    }

    @PatchMapping
    public ResponseEntity<Void> updateProduct(@RequestBody @Valid UpdateProductRecord updateProductRecord){
        this.productService.updateProduct(updateProductRecord);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteProduct(@RequestBody @Valid DeleteProductRecord deleteProductRecord){
        this.productService.deleteProduct(deleteProductRecord);
        return ResponseEntity.noContent().build();
    }
}
