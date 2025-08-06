package com.demoCV.SpringBootCrud.persistance.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.demoCV.SpringBootCrud.persistance.IProductDAO;
import com.demoCV.SpringBootCrud.persistance.entity.Product;
import com.demoCV.SpringBootCrud.repository.ProductRepository;

@Component
public class ProductDAOImpl implements IProductDAO{

	@Autowired
	private ProductRepository productRepository;
	
	@Override
	public List<Product> findAll() {
		return (List<Product>) productRepository.findAll();
	}

	@Override
	public Optional<Product> findById(Long id) {
		return productRepository.findById(id);
	}

	@Override
	public void save(Product product) {
		productRepository.save(product);
		
	}

	@Override
	public void deleteById(Long id) {
		productRepository.deleteById(id);
		
	}

	

}
