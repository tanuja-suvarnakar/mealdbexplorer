package com.mealdbexplorer.dto;

import lombok.Data;

import java.util.List;

@Data
public class CategoryApiResponse {
	private List<CategoryApiItem> categories;
}