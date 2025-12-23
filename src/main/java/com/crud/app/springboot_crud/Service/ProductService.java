package com.crud.app.springboot_crud.Service;

import java.util.List;
import java.util.Optional;

import com.crud.app.springboot_crud.Model.Product;

public interface ProductService {

    List<Product> getAllProducts();
    Optional<Product> getProductById(Long id);
    Product saveProduct(Product product);
    Optional<Product> updateProduct(Long id,Product product);
    Optional<Product> delete(Long id);
}
