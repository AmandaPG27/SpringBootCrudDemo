package com.demoCV.SpringBootCrud.controller;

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

import com.demoCV.SpringBootCrud.controller.DTO.MakerDTO;
import com.demoCV.SpringBootCrud.persistance.entity.Maker;
import com.demoCV.SpringBootCrud.service.IMakerService;

@RestController
@RequestMapping("/api/maker")
public class MakerController {

	@Autowired
	private IMakerService makerService;
	
	
	@GetMapping("/findAll")
	public ResponseEntity<?> findAll(){
		List<MakerDTO> makerList = makerService.findAll()
				.stream()
				.map(p -> MakerDTO.builder()
						.id(p.getId())
						.name(p.getName())
						.productList(p.getProductList())
						.build()).toList();
		
		return ResponseEntity.ok(makerList);
	}
	
	@GetMapping("/findById/{id}")
	public ResponseEntity<?> findById(@PathVariable Long id){
		
		if(id != null) {
			
			Optional<Maker> maker = makerService.findById(id);
			if(maker.isPresent()) {
				Maker m = maker.get();
				
				MakerDTO makerReal = MakerDTO.builder()
						.id(m.getId())
						.name(m.getName())
						.productList(m.getProductList())
						.build();
				
				return ResponseEntity.ok(makerReal);				
			}		
			return ResponseEntity.notFound().build();			
		}		
		return ResponseEntity.badRequest().build();		
	}
	
	
	@PostMapping("/save")
	public ResponseEntity<?> save(@RequestBody MakerDTO makerDTO){
		if(makerDTO.getName().isBlank()) {
			return ResponseEntity.badRequest().build();
		}
		
		makerService.save(Maker.builder()
				.name(makerDTO.getName()).build());
		
		return ResponseEntity.ok("Registro creado");		
	}

	@DeleteMapping("/deleteById/{id}")
	public ResponseEntity<?> deleteById(@PathVariable Long id){
		
		if(id != null) {
			Optional<Maker> maker = makerService.findById(id);
			
			if(maker.isPresent()) {
				makerService.deleteById(id);
				return ResponseEntity.ok("Registro borrado");
			}
			
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.badRequest().build();
		
	}
}
