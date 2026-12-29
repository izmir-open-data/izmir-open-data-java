<p align="center">
  <img src="https://izmir-open-data.github.io/assets/avatar.svg" alt="izmir-open-data-java logo" width="140" height="140" />
</p>

# izmir-open-data-java

Asynchronous, type-safe Java 17 `record` SDK for Izmir Metropolitan Municipality Open Data Portal (`acikveri.bizizmir.com`) and Open API (`openapi.izmir.bel.tr`).

[![CI Pipeline](https://github.com/izmir-open-data/izmir-open-data-java/actions/workflows/ci.yml/badge.svg)](https://github.com/izmir-open-data/izmir-open-data-java/actions/workflows/ci.yml)
[![Pages Deployment](https://github.com/izmir-open-data/izmir-open-data-java/actions/workflows/pages.yml/badge.svg)](https://github.com/izmir-open-data/izmir-open-data-java/actions/workflows/pages.yml)
[![Java 17+](https://img.shields.io/badge/Java-17%2B-0284c7.svg)](https://adoptium.net/)
[![Gradle](https://img.shields.io/badge/Gradle-Kotlin%20DSL-02303A.svg)](https://gradle.org/)
[![OkHttp](https://img.shields.io/badge/OkHttp-4.12-16a34a.svg)](https://square.github.io/okhttp/)
[![License](https://img.shields.io/badge/License-Apache_2.0-blue.svg)](LICENSE)

[Türkçe](README.md) | [English](README.en.md) | [Website](https://izmir-open-data.github.io/izmir-open-data-java/) | [Organization Portal](https://izmir-open-data.github.io/)

---

## At a Glance

| Component | Entrypoint | Scope |
| :--- | :--- | :--- |
| Core SDK | `IzmirDataClientBuilder.builder().build()` | 31 service namespaces (30 municipal Open API services + CKAN v3), sync and `CompletableFuture` async calls. |
| CKAN Query Builder | `client.ckan().query(resourceId)` | Fluent Datastore queries (`where`, `search`, `sort`, `fields`, `page`) and catalog search. |
| Reliability Layer | `MemoryCache`, `RetryInterceptor`, `HealthChecker` | Thread-safe TTL/FIFO cache, exponential backoff with `Retry-After` and jitter, SSRF protection, and health checks. |
| GeoJSON Converter | `GeoJsonConverter` | Converts municipal coordinate conventions into RFC 7946 `FeatureCollection` objects. |

## Installation

### Gradle (Kotlin DSL)

```kotlin
repositories {
    mavenCentral()
    maven {
        url = uri("https://maven.pkg.github.com/izmir-open-data/izmir-open-data-java")
        credentials {
            username = System.getenv("GITHUB_ACTOR")
            password = System.getenv("GITHUB_TOKEN")
        }
    }
}

dependencies {
    implementation("com.atacan.izmir.opendata:izmir-open-data-java:1.1.0")
}
```

## Quick Start

```java
import com.atacan.izmir.opendata.IzmirDataClient;
import com.atacan.izmir.opendata.IzmirDataClientBuilder;
import com.atacan.izmir.opendata.geojson.GeoJsonConverter;
import java.time.Duration;

IzmirDataClient client = IzmirDataClientBuilder.builder()
    .timeout(Duration.ofSeconds(15))
    .cache(true)
    .retry(true)
    .build();

var pharmacies = client.eczaneler().getNobetciList();
var catalog = client.ckan().searchPackages("otopark", 10, 0);
var records = client.ckan().query("RESOURCE_UUID").where("ILCE", "KONAK").page(1, 20).execute();
var health = client.checkHealth();
```

## Build & Test

```bash
./gradlew spotlessCheck checkstyleMain checkstyleTest
./gradlew test       # Offline JUnit 5 + OkHttp MockWebServer tests
./gradlew liveTest   # Live municipal API tests
```

## Documentation & Governance

- [Service List](docs/SERVICES.md)
- [Roadmap](ROADMAP.md) & [Changelog](CHANGELOG.md)
- [Agent Guide](AGENTS.md)
- [Contributing](https://github.com/izmir-open-data/.github/blob/main/CONTRIBUTING.md) & [Security](https://github.com/izmir-open-data/.github/blob/main/SECURITY.md)

## License

[Apache-2.0](LICENSE). Independent open-source project not officially affiliated with Izmir Metropolitan Municipality.
