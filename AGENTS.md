# AGENTS.md

- `izmir-open-data-java` v1.1.0<!-- x-release-please-version -->: Java 17 Gradle (Kotlin DSL) SDK wrapping Izmir Metropolitan Municipality Open API and CKAN v3 services.
- Build & checks: `./gradlew spotlessCheck checkstyleMain checkstyleTest test` (offline JUnit 5 + MockWebServer); `./gradlew liveTest` for live API checks.
- Code style: Google Java Format via Spotless (`./gradlew spotlessApply`) and `config/checkstyle/checkstyle.xml`.
- Architecture: `IzmirDataClientBuilder` -> `ApiClient` (OkHttp + Jackson + `CacheProvider` + `RetryInterceptor` + SSRF guard) -> `IzmirDataClientImpl` (31 services including `ckan()`).
- Release automation: Release Please (`release-please-config.json`, `.release-please-manifest.json`); do not bump versions manually.
