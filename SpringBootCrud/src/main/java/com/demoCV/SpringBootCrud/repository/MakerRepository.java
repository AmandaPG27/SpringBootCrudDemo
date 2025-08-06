package com.demoCV.SpringBootCrud.repository;

import org.springframework.data.repository.CrudRepository;

import com.demoCV.SpringBootCrud.persistance.entity.Maker;

public interface MakerRepository extends CrudRepository<Maker, Long> {

}
