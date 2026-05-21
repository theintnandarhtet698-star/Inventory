package com.example.Inventory.service;

import com.example.Inventory.entity.Product;
import java.util.List;

public interface ProductService {
    List<Product> saveProducts(List<Product> products);
    List<Product> getAllProducts();
    Product getProductById(Long id);
    Product updateProduct(Long id, Product product);
	void delete(Long id);
}