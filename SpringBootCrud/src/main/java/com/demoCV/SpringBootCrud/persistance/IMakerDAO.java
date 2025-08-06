package com.demoCV.SpringBootCrud.persistance;

import java.util.List;
import java.util.Optional;

import com.demoCV.SpringBootCrud.persistance.entity.Maker;

public interface IMakerDAO {
	List<Maker> findAll();
	Optional<Maker> findById(Long id);
	void save(Maker maker);
	void deleteById(Long id);
}
