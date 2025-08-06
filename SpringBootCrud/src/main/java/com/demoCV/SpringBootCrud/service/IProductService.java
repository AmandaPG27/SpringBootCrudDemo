package com.demoCV.SpringBootCrud.service;

import java.util.List;
import java.util.Optional;

import com.demoCV.SpringBootCrud.persistance.entity.Product;

public interface IProductService {

	List<Product> findAll();
	Optional<Product> findById(Long id);
	void save(Product p);
	void deleteById(Long id);
}
