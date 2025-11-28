package com.mealdbexplorer.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class MealSummaryDto {
	private String id;
	private String name;
	private String thumbnailUrl;
	private String category;
	private String area;
	private List<String> tags;
}