package com.bci.firstapp.service;

import com.bci.firstapp.model.Product;
import com.bci.firstapp.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public void saveProduct(Product product) {
        productRepository.save(product);
    }

    public Product getProductById(Long id) {
        Optional<Product> optional = productRepository.findById(id);
        Product product = null;
        if (optional.isPresent()) {
            product = optional.get();
        } else {
            throw new RuntimeException("Product not found for id :: " + id);
        }
        return product;
    }

    // මෙන්න මේ method එක නැති නිසා තමයි කන්ට්‍රෝලර් එකේ රතු පාට ඉර වැටිලා තියෙන්නේ:
    public void deleteProductById(Long id) {
        this.productRepository.deleteById(id);
    }
}