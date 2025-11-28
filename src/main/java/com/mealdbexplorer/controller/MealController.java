package com.mealdbexplorer.controller;

import org.springframework.web.bind.annotation.*;

import com.mealdbexplorer.dto.*;
import com.mealdbexplorer.service.*;

import java.util.List;

@RestController
@RequestMapping("/api/meals")
public class MealController {

	private final MealService mealService;

	public MealController(MealService mealService) {
		this.mealService = mealService;
	}

	// GET /api/meals/search?query=chicken
	@GetMapping("/search")
	public List<MealSummaryDto> searchMeals(@RequestParam("query") String query) {
		return mealService.searchMeals(query);
	}

	// GET /api/meals/categories
	@GetMapping("/categories")
	public List<CategoryDto> getCategories() {
		return mealService.getCategories();
	}

	// GET /api/meals/category/Seafood
	@GetMapping("/category/{category}")
	public List<MealSummaryDto> getMealsByCategory(@PathVariable("category") String category) {
		return mealService.getMealsByCategory(category);
	}

	// GET /api/meals/random
	@GetMapping("/random")
	public MealDetailDto getRandomMeal() {
		return mealService.getRandomMeal();
	}

	// GET /api/meals/{id}
	@GetMapping("/{id}")
	public MealDetailDto getMealById(@PathVariable("id") String id) {
		return mealService.getMealById(id);
	}
}