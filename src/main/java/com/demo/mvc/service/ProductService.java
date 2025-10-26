

package com.demo.mvc.service;

import com.demo.mvc.entity.Product;
import com.demo.mvc.repository.ProductRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<Product> findAll() {
        return this.repo.findAll();
    }

    public Product save(Product p) {
        return (Product)this.repo.save(p);
    }
}
