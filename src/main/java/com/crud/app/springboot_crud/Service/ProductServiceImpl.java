package com.crud.app.springboot_crud.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.crud.app.springboot_crud.Model.Product;
import com.crud.app.springboot_crud.Repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository productRepository;

    @Transactional(readOnly = true)
    @Override
    public List<Product> getAllProducts() {
        
        return (List<Product>) productRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    @Override
    public Optional<Product> getProductById(Long id) {
        
        return productRepository.findById(id);
    }
    
    @Transactional
    @Override
    public Product saveProduct(Product product) {
        
        return productRepository.save(product);
    }
    
    @Transactional
    @Override
    public Optional<Product> delete(Long id) {
        Optional<Product> productOptional = productRepository.findById(id);
        productOptional.ifPresent(productDB -> {
            productRepository.delete(productDB);
        });
        
        return productOptional;
    }

    @Override
    public Optional<Product> updateProduct(Long id, Product product) {
         Optional<Product> productOptional = productRepository.findById(id);
        if (productOptional.isPresent()) {
            Product productDB = productOptional.orElseThrow();
            productDB.setName(product.getName());
            productDB.setDescription(product.getDescription());
            productDB.setPrice(product.getPrice());
            return Optional.of(productRepository.save(productDB));
        }
        
        return productOptional;
       
    }

    }
    

