package com.mealdbexplorer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class IngredientDto {
	private String name;
	private String measure;
}