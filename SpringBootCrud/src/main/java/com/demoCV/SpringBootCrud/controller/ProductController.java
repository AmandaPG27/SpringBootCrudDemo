package com.demoCV.SpringBootCrud.controller;


import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demoCV.SpringBootCrud.controller.DTO.ProductDTO;
import com.demoCV.SpringBootCrud.persistance.entity.Product;
import com.demoCV.SpringBootCrud.service.IProductService;

@RestController
@RequestMapping("/api/product")
public class ProductController {
	
	@Autowired
	private IProductService productService;
	
	@GetMapping("/findAll")
	public ResponseEntity<?> findAll(){
		List<ProductDTO> listaDtos= productService.findAll()
				.stream()
				.map(p -> ProductDTO.builder()
						.id(p.getId())
						.name(p.getName())
						.price(p.getPrice())
						.maker(p.getMaker())
						.build()).toList();

		return ResponseEntity.ok(listaDtos);
	}
	
	@GetMapping("/find/{id}")
	public ResponseEntity<?> findById(@PathVariable Long id){
		Optional<Product> product= productService.findById(id);

			if(product.isPresent()) {
				
				Product p = product.get();
				
				ProductDTO productoDto = ProductDTO.builder()
						.id(p.getId())
						.name(p.getName())
						.price(p.getPrice())
						.maker(p.getMaker())
						.build();
				
				return ResponseEntity.ok(productoDto);
				
			}
			
			return  ResponseEntity.notFound().build();
	}
	
	@PostMapping("/save")
	public ResponseEntity<?> save(@RequestBody ProductDTO productDTO) throws URISyntaxException{
		if(productDTO.getName().isBlank() || productDTO.getPrice() == null || productDTO.getMaker() == null) {
			return ResponseEntity.badRequest().build();
		}
		
		productService.save(Product.builder()
				.name(productDTO.getName())
				.price(productDTO.getPrice())
				.maker(productDTO.getMaker())
				.build());
		
		return ResponseEntity.created(new URI("/api/maker/save")).build();	
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteById(@PathVariable Long id){
		
		if(id != null) {
			Optional<Product> p = productService.findById(id);
			
			if(p.isPresent()) {
				
				productService.deleteById(id);
				return ResponseEntity.ok("Registro borrado");
				
			}
			
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.badRequest().build();
	}
	
}
