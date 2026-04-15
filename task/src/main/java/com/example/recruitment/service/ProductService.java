package com.example.recruitment.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.recruitment.dto.GetAllProductsDto;
import com.example.recruitment.model.Producer;
import com.example.recruitment.model.Product;
import com.example.recruitment.records.product.DeleteProductRecord;
import com.example.recruitment.records.product.ProductRecord;
import com.example.recruitment.records.product.UpdateProductRecord;
import com.example.recruitment.repository.ProducerRepository;
import com.example.recruitment.repository.ProductRepository;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final ProducerRepository producerRepository;

    public ProductService(ProductRepository productRepository, ProducerRepository producerRepository){
        this.productRepository = productRepository;
        this.producerRepository = producerRepository;
    }

    @Transactional(readOnly = true)
    public List<GetAllProductsDto> getAllProducts(){
        List<Product> products = this.productRepository.findAll();
        List<GetAllProductsDto> response = mapToDto(products);

        return response;
    }

    @Transactional(readOnly = true)
    public List<GetAllProductsDto> searchProducts(String query){
        List<Product> products = this.productRepository.findByProductNameQuery(query);
        List<GetAllProductsDto> response = mapToDto(products);

        return response;
    }

    @Transactional
    public UUID addProduct(ProductRecord productRecord){
        Producer producer = this.producerRepository.findByName(productRecord.producerName());
        if(producer == null){
            throw new NoSuchElementException("Producer not found: " + productRecord.producerName());
        }
        Product product = new Product();
        product.setName(productRecord.name());
        product.setProducer(producer);
        product.setPrice(productRecord.price());
        product.setAttributes(productRecord.attributes());
        productRepository.save(product);

        return product.getId();
    }

    @Transactional
    public void updateProduct(UpdateProductRecord updateProductRecord){
        Product product = this.productRepository.findById(updateProductRecord.id())
            .orElseThrow(() -> new NoSuchElementException("Product not found " + updateProductRecord.id()));

        if(updateProductRecord.newName() != null){
            product.setName(updateProductRecord.newName());
        }
        
        if(updateProductRecord.newPrice() != null){
            product.setPrice(updateProductRecord.newPrice());
        }

        if(updateProductRecord.attributes() != null){
            Map<String, Object> existing = product.getAttributes() != null ? product.getAttributes() : new HashMap<>();
            Map<String, Object> merged = new HashMap<>(existing);
            merged.putAll(updateProductRecord.attributes());
            product.setAttributes(merged);
        }

        this.productRepository.save(product);
    }

    @Transactional
    public void deleteProduct(DeleteProductRecord deleteProductRecord){
        Product product = this.productRepository.findById(deleteProductRecord.id())
            .orElseThrow(() -> new NoSuchElementException("Product not found: "+deleteProductRecord.id()));

        this.productRepository.delete(product);
    }

    // Could have been replace with one .stream() method but this is more readable
    private List<GetAllProductsDto> mapToDto(List<Product> products){
        List<GetAllProductsDto> response = new ArrayList<>();
        for(Product p : products){
            GetAllProductsDto dto = new GetAllProductsDto();
            dto.setId(p.getId());
            dto.setName(p.getName());
            dto.setPrice(p.getPrice());
            dto.setProducerName(p.getProducer().getName());
            dto.setAttributes(p.getAttributes());
            response.add(dto);
        }
        return response;
    }
}
