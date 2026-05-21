package com.example.Inventory.service.impl;

import com.example.Inventory.entity.Product;
import com.example.Inventory.repository.ProductRepository;
import com.example.Inventory.service.ProductService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    // Constructor Injection
    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> saveProducts(List<Product> products) {
        return repository.saveAll(products);
    }

    @Override
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    @Override
    public Product getProductById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    	@Override
    	public Product updateProduct(Long id, Product product) {
    	    Product existingProduct = getProductById(id);
    	    
    	    existingProduct.setName(product.getName()); 
    	    existingProduct.setCategory(product.getCategory());
    	    existingProduct.setStock(product.getStock());
    	    
    	    return repository.save(existingProduct);
    	}

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

	
}