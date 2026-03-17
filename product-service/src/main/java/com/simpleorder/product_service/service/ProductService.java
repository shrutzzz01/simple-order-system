package com.simpleorder.product_service.service;

import com.simpleorder.product_service.DTO.*;
import com.simpleorder.product_service.Mapper.ProdMapper;
import com.simpleorder.product_service.entity.*;
import com.simpleorder.product_service.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

@Service
public class ProductService {
    public final ProductRepository productRepository;
    public final ProdMapper mapper;
    public ProductService(ProductRepository productRepository, ProdMapper mapper){
        this.productRepository=productRepository;
        this.mapper=mapper;
    }
    public ProdResponse createProduct(ProdRequest prodRequest){
        Product prod=mapper.toEntity(prodRequest);
        Product product=productRepository.save(prod);
        return mapper.toResponse(product);
    }
    public List<ProdResponse> getAllProducts(){
        return productRepository.findAll().stream().map(mapper::toResponse).toList();
    }
    public List<ProdResponse> getByCategory(Category category){
        List<Product> products=productRepository.findByCategory(category);
        if(products.isEmpty()){
            return new ArrayList<>();
        }
        return products.stream().map(mapper::toResponse).toList();
    }
    public BigDecimal getPriceById(Long id){
        Product prod=productRepository.findByProdId(id).orElseThrow(()->new RuntimeException("Product not found"));
        return prod.getPrice();
    }
    public Integer getQuantityById(Long id){
        Product prod=productRepository.findByProdId(id).orElseThrow(()->new RuntimeException("Product not found"));
        return prod.getQuantity();
    }
    public void updateQuantity(Long id, Integer quantity){
        Product prod=productRepository.findByProdId(id).orElseThrow(()-> new RuntimeException("Product not found"));
        Integer quan=prod.getQuantity()-quantity;
        prod.setQuantity(quan);
        productRepository.save(prod);
    }
    public List<ProdResponse> findByDescriptionContaining(String keyword){
        List<Product> products=productRepository.findByDescriptionContaining(keyword);
        if(products.isEmpty()){
            return new ArrayList<>();
        }
        return products.stream().map(mapper::toResponse).toList();
    }
    public List<ProdResponse> findByPriceBetweenAndCategory(BigDecimal minPrice, BigDecimal maxPrice, Category category){
        List<Product> products=productRepository.findByPriceBetweenAndCategory(minPrice, maxPrice, category);
        if(products.isEmpty()){
            return new ArrayList<>();
        }
        return products.stream().map(mapper::toResponse).toList();
    }
    public ProdResponse updateProduct(ProdRequest prodRequest, Long prodId){
        Product prod=productRepository.findByProdId(prodId).orElseThrow(()->new RuntimeException("No product found"));
        prod.setName(prodRequest.name());
        prod.setDescription(prodRequest.description());
        prod.setCategory(prodRequest.category());
        prod.setPrice(prodRequest.price());
        prod.setQuantity(prodRequest.quantity());
        Product product=productRepository.save(prod);
        return mapper.toResponse(product);
    }
    public void deleteProd(Long prodId){
        Product prod=productRepository.findByProdId(prodId).orElseThrow(()->new RuntimeException("No product found"));
        productRepository.delete(prod);
    }
}
