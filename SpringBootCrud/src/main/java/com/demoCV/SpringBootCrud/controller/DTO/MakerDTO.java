package com.demoCV.SpringBootCrud.controller.DTO;

import java.util.ArrayList;
import java.util.List;

import com.demoCV.SpringBootCrud.persistance.entity.Product;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class MakerDTO {

	private Long id;
	private String name;
	private List<Product> productList = new ArrayList<>();

}
