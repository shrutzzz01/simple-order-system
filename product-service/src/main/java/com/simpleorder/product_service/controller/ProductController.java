package com.simpleorder.product_service.controller;

import com.simpleorder.product_service.DTO.*;
import com.simpleorder.product_service.entity.*;
import com.simpleorder.product_service.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.*;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;
    public ProductController(ProductService productService){
        this.productService=productService;
    }
    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public ProdResponse create(@Valid @RequestBody ProdRequest prodRequest){
        return productService.createProduct(prodRequest);
    }
    @GetMapping
    public List<ProdResponse> getProducts(){
        return productService.getAllProducts();
    }
    @GetMapping("/byCategory")
    public List<ProdResponse> getByCategory(@RequestParam Category category){
        return productService.getByCategory(category);
    }
    @GetMapping("/containingDescription")
    public List<ProdResponse> getByDescription(@RequestParam String keyword){
        return productService.findByDescriptionContaining(keyword);
    }
    @GetMapping("/priceAndCategory")
    public List<ProdResponse> getByPriceAndCategory(@Valid @RequestParam BigDecimal minPrice, @RequestParam BigDecimal maxPrice, @RequestParam Category category){
        return productService.findByPriceBetweenAndCategory(minPrice, maxPrice, category);
    }
    @GetMapping("/priceById/{id}")
    public BigDecimal getPriceById(@PathVariable Long id){
        return productService.getPriceById(id);
    }
    @GetMapping("/quantityById/{id}")
    public Integer getQuantityById(@PathVariable Long id){
        return productService.getQuantityById(id);
    }
    @PutMapping("/updatePrice/{id}")
    public void updateQuantityById(@PathVariable Long id, @RequestParam Integer quantity){
        productService.updateQuantity(id, quantity);
    }
    @PutMapping("/update/{prodId}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ProdResponse update(@Valid @RequestBody ProdRequest prodRequest, @PathVariable Long prodId){
        return productService.updateProduct(prodRequest, prodId);
    }
    @DeleteMapping("/delete/{prodId}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Map<String, String>> delete(@PathVariable Long prodId){
        productService.deleteProd(prodId);
        Map<String, String> map=new HashMap<>();
        map.put("message", "Product deleted successfully");
        return ResponseEntity.ok(map);
    }
}
