# izmir-open-data-java

İzmir Büyükşehir Belediyesi Açık Veri Portalı (`acikveri.bizizmir.com`) ve Open API (`openapi.izmir.bel.tr`) servisleri için Java 17 `record` tabanlı, asenkron ve tip güvenli SDK.

[![CI Pipeline](https://github.com/izmir-open-data/izmir-open-data-java/actions/workflows/ci.yml/badge.svg)](https://github.com/izmir-open-data/izmir-open-data-java/actions/workflows/ci.yml)
[![Pages Deployment](https://github.com/izmir-open-data/izmir-open-data-java/actions/workflows/pages.yml/badge.svg)](https://github.com/izmir-open-data/izmir-open-data-java/actions/workflows/pages.yml)
[![Java 17+](https://img.shields.io/badge/Java-17%2B-0284c7.svg)](https://adoptium.net/)
[![License](https://img.shields.io/badge/License-Apache_2.0-blue.svg)](LICENSE)

[Türkçe](README.md) | [English](README.en.md) | [Web Sitesi](https://izmir-open-data.github.io/izmir-open-data-java/) | [Organizasyon Portalı](https://izmir-open-data.github.io/)

---

## Özellikler

- **31 Servis Ad Alanı:** ESHOT, İZBAN, Metro, Tramvay, Vapur, BİSİM, İZSU, Nöbetçi Eczaneler, Otopark, CBS, Etkinlikler ve **CKAN v3 (`ckan()`)**.
- **Akıcı CKAN Sorgu Oluşturucu:** `CkanQueryBuilder` ile `where`, `search`, `sort`, `fields` ve `page` destekli Datastore sorguları.
- **Kararlılık Katmanı:** İş parçacığı güvenli TTL `MemoryCache`, `Retry-After` ve jitter destekli `RetryInterceptor`, SSRF/path-traversal koruması ve `checkHealth()` sağlık kontrolü.
- **RFC 7946 GeoJSON Dönüştürücü:** `GeoJsonConverter` ile Türkçe virgüllü koordinatları ve belediye alan adlarını (`BOYLAM`/`ENLEM`, `LokasyonX`/`LokasyonY`) standart `FeatureCollection` yapısına dönüştürme.
- **Java 17 Records ve Asenkron API:** OkHttp3 + Jackson + `CompletableFuture` ile değişmez DTO modelleri.

## Kurulum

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
    implementation("com.atacan.izmir.opendata:izmir-open-data-java:1.0.0")
}
```

### Yerel Kurulum

```bash
git clone https://github.com/izmir-open-data/izmir-open-data-java.git
cd izmir-open-data-java
./gradlew publishToMavenLocal
```

## Hızlı Başlangıç

```java
import com.atacan.izmir.opendata.IzmirDataClient;
import com.atacan.izmir.opendata.IzmirDataClientBuilder;
import java.time.Duration;

public class Main {
  public static void main(String[] args) {
    IzmirDataClient client = IzmirDataClientBuilder.builder()
        .timeout(Duration.ofSeconds(15))
        .cache(true)
        .retry(true)
        .build();

    // Nöbetçi eczaneler (senkron)
    var eczaneler = client.eczaneler().getNobetciList();
    System.out.println("Nöbetçi eczane sayısı: " + eczaneler.size());

    // ESHOT hatları (asenkron)
    client.eshot().getHatlarAsync().thenAccept(hatlar ->
        System.out.println("ESHOT hat sayısı: " + hatlar.size())
    ).join();

    // CKAN kataloğu ve Datastore sorgusu
    var paketler = client.ckan().searchPackages("otopark", 5, 0);
    System.out.println("Bulunan veri seti: " + paketler.count());

    // Upstream sağlık kontrolü
    var health = client.checkHealth();
    System.out.println("Durum: " + health.overallStatus());
  }
}
```

## Dokümantasyon

- [Servisler Listesi](docs/SERVICES.md)
- [Yol Haritası](ROADMAP.md)
- [Değişiklik Günlüğü](CHANGELOG.md)
- [Geliştirici Rehberi](AGENTS.md)

## Geliştirme ve Test

```bash
./gradlew spotlessCheck checkstyleMain checkstyleTest
./gradlew test       # Çevrimdışı JUnit 5 + MockWebServer testleri
./gradlew liveTest   # Canlı belediye API testleri
```

## Lisans

[Apache-2.0](LICENSE)
