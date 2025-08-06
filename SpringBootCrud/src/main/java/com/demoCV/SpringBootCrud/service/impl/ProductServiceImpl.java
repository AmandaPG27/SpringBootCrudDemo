package com.demoCV.SpringBootCrud.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demoCV.SpringBootCrud.persistance.IProductDAO;
import com.demoCV.SpringBootCrud.persistance.entity.Product;
import com.demoCV.SpringBootCrud.service.IProductService;

@Service
public class ProductServiceImpl implements IProductService{

	@Autowired
	private IProductDAO productDAO;
	
	@Override
	public List<Product> findAll() {
		return productDAO.findAll();
	}

	@Override
	public Optional<Product> findById(Long id) {
		return productDAO.findById(id);
	}

	@Override
	public void save(Product p) {
		productDAO.save(p);
		
	}

	@Override
	public void deleteById(Long id) {
		productDAO.deleteById(id);
		
	}

	

}
