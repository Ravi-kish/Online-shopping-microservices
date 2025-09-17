package com.onlineShopping.product_service.service;

import com.onlineShopping.product_service.dto.ProductRequest;
import com.onlineShopping.product_service.dto.ProductResponse;
import com.onlineShopping.product_service.model.Product;
import com.onlineShopping.product_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final ProductRepository productRepository;

    public void createProduct(ProductRequest productRequest){
      Product product = Product.builder()
              .name(productRequest.getName())
              .description(productRequest.getDescription())
              .price(productRequest.getPrice())
              .build();

      productRepository.save(product);
      log.info("product " + product.getId() +"is saved");
  }

    public List<ProductResponse> getAllProducts() {
      List<Product> products =  productRepository.findAll();

      return products.stream().map(this::mapToProductRespone).toList();
    }

    private ProductResponse mapToProductRespone(Product product) {

        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .build();
    }
}
