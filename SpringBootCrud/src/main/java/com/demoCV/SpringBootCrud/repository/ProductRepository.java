package com.demoCV.SpringBootCrud.repository;

import org.springframework.data.repository.CrudRepository;

import com.demoCV.SpringBootCrud.persistance.entity.Product;

public interface ProductRepository extends CrudRepository<Product,Long>{

}
