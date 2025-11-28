package com.mealdbexplorer.service;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.mealdbexplorer.dto.CategoryApiItem;
import com.mealdbexplorer.dto.CategoryDto;
import com.mealdbexplorer.dto.IngredientDto;
import com.mealdbexplorer.dto.MealDbMeal;
import com.mealdbexplorer.dto.MealDetailDto;
import com.mealdbexplorer.dto.MealSummaryDto;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class MealService {

	private final MealApiClient apiClient;

	public MealService(MealApiClient apiClient) {
		this.apiClient = apiClient;
	}

	public List<MealSummaryDto> searchMeals(String query) {
		List<MealDbMeal> meals = apiClient.searchMeals(query);
		List<MealSummaryDto> result = new ArrayList<>();
		for (MealDbMeal meal : meals) {
			result.add(toSummary(meal));
		}
		return result;
	}

	public List<CategoryDto> getCategories() {
		List<CategoryApiItem> items = apiClient.getCategories();
		List<CategoryDto> result = new ArrayList<>();
		for (CategoryApiItem item : items) {
			result.add(CategoryDto.builder().name(item.getStrCategory()).thumbnailUrl(item.getStrCategoryThumb())
					.description(item.getStrCategoryDescription()).build());
		}
		return result;
	}

	public List<MealSummaryDto> getMealsByCategory(String category) {
		List<MealDbMeal> meals = apiClient.getMealsByCategory(category);
		List<MealSummaryDto> result = new ArrayList<>();
		for (MealDbMeal meal : meals) {
			result.add(MealSummaryDto.builder().id(meal.getIdMeal()).name(meal.getStrMeal())
					.thumbnailUrl(meal.getStrMealThumb()).category(category).build());
		}
		return result;
	}

	public MealDetailDto getMealById(String id) {
		MealDbMeal meal = apiClient.getMealById(id);
		return toDetail(meal);
	}

	public MealDetailDto getRandomMeal() {
		MealDbMeal meal = apiClient.getRandomMeal();
		return toDetail(meal);
	}

	// ---- Mapping helpers ----

	private MealSummaryDto toSummary(MealDbMeal meal) {
		return MealSummaryDto.builder().id(meal.getIdMeal()).name(meal.getStrMeal())
				.thumbnailUrl(meal.getStrMealThumb()).category(meal.getStrCategory()).area(meal.getStrArea())
				.tags(splitTags(meal.getStrTags())).build();
	}

	private MealDetailDto toDetail(MealDbMeal meal) {
		return MealDetailDto.builder().id(meal.getIdMeal()).name(meal.getStrMeal()).category(meal.getStrCategory())
				.area(meal.getStrArea()).instructions(meal.getStrInstructions()).thumbnailUrl(meal.getStrMealThumb())
				.tags(splitTags(meal.getStrTags())).youtubeUrl(meal.getStrYoutube()).ingredients(buildIngredients(meal))
				.build();
	}

	private List<String> splitTags(String tagsStr) {
		if (!StringUtils.hasText(tagsStr)) {
			return List.of();
		}
		String[] parts = tagsStr.split(",");
		return Arrays.stream(parts).map(String::trim).filter(StringUtils::hasText).toList();
	}

	private List<IngredientDto> buildIngredients(MealDbMeal meal) {
		List<IngredientDto> ingredients = new ArrayList<>();
		addIngredient(ingredients, meal.getStrIngredient1(), meal.getStrMeasure1());
		addIngredient(ingredients, meal.getStrIngredient2(), meal.getStrMeasure2());
		addIngredient(ingredients, meal.getStrIngredient3(), meal.getStrMeasure3());
		addIngredient(ingredients, meal.getStrIngredient4(), meal.getStrMeasure4());
		addIngredient(ingredients, meal.getStrIngredient5(), meal.getStrMeasure5());
		addIngredient(ingredients, meal.getStrIngredient6(), meal.getStrMeasure6());
		addIngredient(ingredients, meal.getStrIngredient7(), meal.getStrMeasure7());
		addIngredient(ingredients, meal.getStrIngredient8(), meal.getStrMeasure8());
		addIngredient(ingredients, meal.getStrIngredient9(), meal.getStrMeasure9());
		addIngredient(ingredients, meal.getStrIngredient10(), meal.getStrMeasure10());
		addIngredient(ingredients, meal.getStrIngredient11(), meal.getStrMeasure11());
		addIngredient(ingredients, meal.getStrIngredient12(), meal.getStrMeasure12());
		addIngredient(ingredients, meal.getStrIngredient13(), meal.getStrMeasure13());
		addIngredient(ingredients, meal.getStrIngredient14(), meal.getStrMeasure14());
		addIngredient(ingredients, meal.getStrIngredient15(), meal.getStrMeasure15());
		addIngredient(ingredients, meal.getStrIngredient16(), meal.getStrMeasure16());
		addIngredient(ingredients, meal.getStrIngredient17(), meal.getStrMeasure17());
		addIngredient(ingredients, meal.getStrIngredient18(), meal.getStrMeasure18());
		addIngredient(ingredients, meal.getStrIngredient19(), meal.getStrMeasure19());
		addIngredient(ingredients, meal.getStrIngredient20(), meal.getStrMeasure20());
		return ingredients;
	}

	private void addIngredient(List<IngredientDto> list, String ingredient, String measure) {
		if (StringUtils.hasText(ingredient)) {
			list.add(new IngredientDto(ingredient.trim(), measure == null ? "" : measure.trim()));
		}
	}
}