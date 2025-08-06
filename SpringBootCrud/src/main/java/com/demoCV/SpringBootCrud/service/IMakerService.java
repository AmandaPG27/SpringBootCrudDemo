package com.demoCV.SpringBootCrud.service;

import java.util.List;
import java.util.Optional;

import com.demoCV.SpringBootCrud.persistance.entity.Maker;

public interface IMakerService {

	List<Maker> findAll();
	Optional<Maker> findById(Long id);
	void save(Maker maker);
	void deleteById(Long id);
}
