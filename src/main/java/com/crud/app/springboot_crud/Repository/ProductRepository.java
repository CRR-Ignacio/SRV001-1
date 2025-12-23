package com.crud.app.springboot_crud.Repository;

import org.springframework.data.repository.CrudRepository;

import com.crud.app.springboot_crud.Model.Product;

public interface ProductRepository extends CrudRepository<Product, Long> {

}
