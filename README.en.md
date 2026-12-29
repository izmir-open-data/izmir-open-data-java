# izmir-open-data-java

Asynchronous, type-safe Java 17 `record` SDK for Izmir Metropolitan Municipality Open Data Portal (`acikveri.bizizmir.com`) and Open API (`openapi.izmir.bel.tr`).

[![CI Pipeline](https://github.com/izmir-open-data/izmir-open-data-java/actions/workflows/ci.yml/badge.svg)](https://github.com/izmir-open-data/izmir-open-data-java/actions/workflows/ci.yml)
[![Pages Deployment](https://github.com/izmir-open-data/izmir-open-data-java/actions/workflows/pages.yml/badge.svg)](https://github.com/izmir-open-data/izmir-open-data-java/actions/workflows/pages.yml)
[![Java 17+](https://img.shields.io/badge/Java-17%2B-0284c7.svg)](https://adoptium.net/)
[![License](https://img.shields.io/badge/License-Apache_2.0-blue.svg)](LICENSE)

[Türkçe](README.md) | [English](README.en.md) | [Website](https://izmir-open-data.github.io/izmir-open-data-java/) | [Organization Portal](https://izmir-open-data.github.io/)

---

## Features

- **31 Service Namespaces:** ESHOT, IZBAN, Metro, Tram, Ferry, BISIM, IZSU, On-Duty Pharmacies, Parking, GIS, Events, and **CKAN v3 (`ckan()`)**.
- **Fluent CKAN Query Builder:** `CkanQueryBuilder` supporting `where`, `search`, `sort`, `fields`, and `page`.
- **Reliability Layer:** Thread-safe TTL `MemoryCache`, `RetryInterceptor` with exponential backoff + `Retry-After` support, SSRF/path-traversal protection, and `checkHealth()` monitoring.
- **RFC 7946 GeoJSON Converter:** `GeoJsonConverter` normalizing municipal coordinates into standard `FeatureCollection` objects.

## Quick Start

```java
IzmirDataClient client = IzmirDataClientBuilder.builder()
    .timeout(Duration.ofSeconds(15))
    .cache(true)
    .retry(true)
    .build();

var pharmacies = client.eczaneler().getNobetciList();
var packages = client.ckan().searchPackages("otopark", 5, 0);
var health = client.checkHealth();
```

## Build & Test

```bash
./gradlew spotlessCheck checkstyleMain checkstyleTest
./gradlew test
./gradlew liveTest
```

## License

[Apache-2.0](LICENSE)
