# TheMealDB Explorer – Backend

Java Spring Boot service that wraps the public [TheMealDB](https://www.themealdb.com/api.php) API and exposes a simplified REST API for the frontend. It also applies caching to reduce external API calls and improve performance.

## Tech Stack

- Java 17
- Spring Boot 3 (Web, Cache)
- Caffeine (in-memory cache)
- WebClient (for HTTP calls to TheMealDB)
- Maven

## Architecture

```text
Angular Frontend → Spring Boot Backend → TheMealDB API
                          |
                       Caffeine
                        Cache

                        The backend acts as a thin wrapper around TheMealDB:

Normalizes responses into clean DTOs
Hides TheMealDB query details from the UI
Adds caching and error handling
Requirements
JDK 17+
Maven 3+
Configuration
src/main/resources/application.yml:
spring.application.name=mealdbexplorer
server.port=8080

logging.level.root=INFO
logging.level.com.example.mealdbexplorer=DEBUG

mealdb.base-url=https://www.themealdb.com/api/json/v1/1
# Used only as documentation; key 1 is encoded in base-url

You can change the server port or TheMealDB base URL if needed.

Caching
Configured in CacheConfig using Caffeine:

Maximum size: 500 entries
Expiry: 10 minutes after write
Cache names:
searchMeals
categories
mealsByCategory
mealById
randomMeal
Annotated with @Cacheable in MealApiClient.

REST API
Base URL: http://localhost:8080/api

1. Search meals
GET /api/meals/search?query={name}

Returns a list of simplified meal summaries.

Example:
GET /api/meals/search?query=chicken


2. Get categories
GET /api/meals/categories

Returns a list of categories, with thumbnail URL and description.

3. Get meals by category
GET /api/meals/category/{category}

Returns a list of meal summaries for the given category.

4. Get random meal
GET /api/meals/random

Returns one full MealDetailDto with ingredients, instructions, and YouTube link.

5. Get meal by id
GET /api/meals/{id}

Returns a MealDetailDto for the given id.

Error Handling
If TheMealDB returns an error or no result:
Uses a custom ExternalApiException or NoSuchElementException
GlobalExceptionHandler converts exceptions to JSON error responses
Typical responses:
502 Bad Gateway when external API fails
404 Not Found when a meal is not found
500 Internal Server Error for unexpected cases
How to Run
From the backend/ folder:
mvn clean install
mvn spring-boot:run

Backend will be available at http://localhost:8080.