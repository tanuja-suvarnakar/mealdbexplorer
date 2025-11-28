package com.mealdbexplorer.config;

import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.TimeUnit;

@Configuration
public class CacheConfig {

	@Bean
	public CacheManager cacheManager() {
		CaffeineCacheManager cacheManager = new CaffeineCacheManager("searchMeals", "categories", "mealsByCategory",
				"mealById", "randomMeal");

		cacheManager.setCaffeine(Caffeine.newBuilder().maximumSize(500) // Max cache size
				.expireAfterWrite(10, TimeUnit.MINUTES) // TTL
		);
		return cacheManager;
	}
}