package com.demoCV.SpringBootCrud.persistance;

import java.util.List;
import java.util.Optional;
import com.demoCV.SpringBootCrud.persistance.entity.Product;

public interface IProductDAO {
	List<Product> findAll();
	Optional<Product> findById(Long id);
	void save(Product product);
	void deleteById(Long id);
	
}
