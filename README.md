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