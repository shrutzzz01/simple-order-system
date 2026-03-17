package com.simpleorder.product_service.Mapper;

import com.simpleorder.product_service.DTO.ProdRequest;
import com.simpleorder.product_service.DTO.ProdResponse;
import com.simpleorder.product_service.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProdMapper {
    public Product toEntity(ProdRequest prodRequest){
        Product prod=new Product();
        prod.setName(prodRequest.name());
        prod.setDescription(prodRequest.description());
        prod.setCategory(prodRequest.category());
        prod.setPrice(prodRequest.price());
        prod.setQuantity(prodRequest.quantity());
        return prod;
    }
    public ProdResponse toResponse(Product product){
        return new ProdResponse(
                product.getProdId(),
                product.getName(),
                product.getDescription(),
                product.getCategory(),
                product.getPrice(),
                product.getQuantity());
    }
}
