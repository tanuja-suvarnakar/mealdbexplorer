package com.mealdbexplorer.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.mealdbexplorer.dto.CategoryApiItem;
import com.mealdbexplorer.dto.CategoryApiResponse;
import com.mealdbexplorer.dto.MealDbMeal;
import com.mealdbexplorer.dto.MealDbResponse;
import com.mealdbexplorer.exception.ExternalApiException;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Service
public class MealApiClient {

	private static final Logger log = LoggerFactory.getLogger(MealApiClient.class);

	private final WebClient webClient;

	public MealApiClient(@Value("${mealdb.base-url}") String baseUrl) {
		this.webClient = WebClient.builder().baseUrl(baseUrl).build();
	}

	@Cacheable(cacheNames = "searchMeals", key = "#query", unless = "#result == null")
	public List<MealDbMeal> searchMeals(String query) {
		log.debug("Calling TheMealDB search for query={}", query);
		MealDbResponse response = webClient.get()
				.uri(uriBuilder -> uriBuilder.path("/search.php").queryParam("s", query).build()).retrieve()
				.onStatus(HttpStatusCode::isError,
						clientResponse -> clientResponse.bodyToMono(String.class)
								.map(body -> new ExternalApiException("Error from TheMealDB: " + body)))
				.bodyToMono(MealDbResponse.class).block();

		return response == null || response.getMeals() == null ? Collections.emptyList() : response.getMeals();
	}

	@Cacheable(cacheNames = "categories")
	public List<CategoryApiItem> getCategories() {
		log.debug("Calling TheMealDB categories");
		CategoryApiResponse response = webClient.get().uri("/categories.php").retrieve()
				.bodyToMono(CategoryApiResponse.class).block();
		return response == null || response.getCategories() == null ? Collections.emptyList()
				: response.getCategories();
	}

	@Cacheable(cacheNames = "mealsByCategory", key = "#category")
	public List<MealDbMeal> getMealsByCategory(String category) {
		log.debug("Calling TheMealDB filter for category={}", category);
		MealDbResponse response = webClient.get()
				.uri(uriBuilder -> uriBuilder.path("/filter.php").queryParam("c", category).build()).retrieve()
				.bodyToMono(MealDbResponse.class).block();
		return response == null || response.getMeals() == null ? Collections.emptyList() : response.getMeals();
	}

	@Cacheable(cacheNames = "mealById", key = "#id")
	public MealDbMeal getMealById(String id) {
		log.debug("Calling TheMealDB lookup for id={}", id);
		MealDbResponse response = webClient.get()
				.uri(uriBuilder -> uriBuilder.path("/lookup.php").queryParam("i", id).build()).retrieve()
				.bodyToMono(MealDbResponse.class).block();
		if (response == null || response.getMeals() == null || response.getMeals().isEmpty()) {
			throw new ExternalApiException("Meal not found with id=" + id);
		}
		return response.getMeals().get(0);
	}

	@Cacheable(cacheNames = "randomMeal")
	public MealDbMeal getRandomMeal() {
		log.debug("Calling TheMealDB random meal");
		MealDbResponse response = webClient.get().uri("/random.php").retrieve().bodyToMono(MealDbResponse.class)
				.block();
		if (response == null || response.getMeals() == null || response.getMeals().isEmpty()) {
			throw new ExternalApiException("No random meal returned from TheMealDB");
		}
		return Objects.requireNonNull(response.getMeals().get(0));
	}
}