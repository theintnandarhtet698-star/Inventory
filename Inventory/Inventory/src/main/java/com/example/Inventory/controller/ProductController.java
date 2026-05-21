package com.example.Inventory.controller;
import com.example.Inventory.entity.Product;
import com.example.Inventory.service.ProductService;


import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    
    private final ProductService service;

    public ProductController(ProductService service) { 
        this.service = service; 
    }

    @PostMapping
    public List<Product> create(@RequestBody List<Product> products) { 
        return service.saveProducts(products); 
    }

    @GetMapping
    public List<Product> list() { 
      
        return service.getAllProducts(); 
    }
    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product pdu) {
    
        return service.updateProduct(id, pdu);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
      
        service.delete(id);
     
        return "Deleted successfully";
    }
}