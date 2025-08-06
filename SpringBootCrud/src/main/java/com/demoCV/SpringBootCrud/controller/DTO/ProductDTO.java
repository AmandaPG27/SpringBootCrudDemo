package com.demoCV.SpringBootCrud.controller.DTO;

import java.math.BigDecimal;

import com.demoCV.SpringBootCrud.persistance.entity.Maker;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {
	private Long id;
	private String name;
	private BigDecimal price;
	private Maker maker;
	

}
