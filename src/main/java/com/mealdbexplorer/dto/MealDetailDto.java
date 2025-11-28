package com.mealdbexplorer.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class MealDetailDto {
	private String id;
	private String name;
	private String category;
	private String area;
	private String instructions;
	private String thumbnailUrl;
	private List<String> tags;
	private String youtubeUrl;
	private List<IngredientDto> ingredients;
}