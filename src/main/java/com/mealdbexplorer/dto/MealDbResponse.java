package com.mealdbexplorer.dto;

import lombok.Data;

import java.util.List;

@Data
public class MealDbResponse {
	private List<MealDbMeal> meals;
}