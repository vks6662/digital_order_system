package com.order.digital.product.service.service;



import com.order.digital.product.service.entity.Product;

import java.util.List;

public interface ProductService {

    Product createProduct(Product product);
    List<Product> getAllProducts();
    Product getProductById(Long id);
}
