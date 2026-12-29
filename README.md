<p align="center">
  <img src="https://izmir-open-data.github.io/assets/avatar.svg" alt="izmir-open-data-java logo" width="140" height="140" />
</p>

# izmir-open-data-java

İzmir Büyükşehir Belediyesi Açık Veri Portalı (`acikveri.bizizmir.com`) ve Open API (`openapi.izmir.bel.tr`) servisleri için Java 17 `record` tabanlı, asenkron ve tip güvenli SDK.

[![CI Pipeline](https://github.com/izmir-open-data/izmir-open-data-java/actions/workflows/ci.yml/badge.svg)](https://github.com/izmir-open-data/izmir-open-data-java/actions/workflows/ci.yml)
[![Pages Deployment](https://github.com/izmir-open-data/izmir-open-data-java/actions/workflows/pages.yml/badge.svg)](https://github.com/izmir-open-data/izmir-open-data-java/actions/workflows/pages.yml)
[![Java 17+](https://img.shields.io/badge/Java-17%2B-0284c7.svg)](https://adoptium.net/)
[![Gradle](https://img.shields.io/badge/Gradle-Kotlin%20DSL-02303A.svg)](https://gradle.org/)
[![OkHttp](https://img.shields.io/badge/OkHttp-4.12-16a34a.svg)](https://square.github.io/okhttp/)
[![License](https://img.shields.io/badge/License-Apache_2.0-blue.svg)](LICENSE)

[Türkçe](README.md) | [English](README.en.md) | [Web Sitesi](https://izmir-open-data.github.io/izmir-open-data-java/) | [Organizasyon Portalı](https://izmir-open-data.github.io/)

---

## Bir Bakışta

| Bileşen | Giriş Noktası | Kapsam |
| :--- | :--- | :--- |
| Çekirdek SDK | `IzmirDataClientBuilder.builder().build()` | 31 servis ad alanı (30 belediye Open API servisi + CKAN v3), senkron ve `CompletableFuture` asenkron metotlar. |
| CKAN Sorgu Oluşturucu | `client.ckan().query(resourceId)` | Akıcı (`where`, `search`, `sort`, `fields`, `page`) Datastore sorgulama ve katalog araması. |
| Kararlılık Katmanı | `MemoryCache`, `RetryInterceptor`, `HealthChecker` | İş parçacığı güvenli TTL/FIFO önbellek, `Retry-After` destekli üstel geri çekilme, SSRF koruması ve sağlık raporu. |
| Mekansal Dönüşüm | `GeoJsonConverter` | Türkçe virgüllü koordinatları ve belediye alan adlarını RFC 7946 `FeatureCollection` yapısına dönüştürme. |

### Uyumluluk

| Ortam | Gereksinim ve Davranış |
| :--- | :--- |
| Java | Java 17 veya üzeri (`sourceCompatibility` / `targetCompatibility = 17`). CI üzerinde Temurin JDK 17 ile doğrulanır. |
| HTTP ve JSON | OkHttp 4.12 + Jackson 2.16 (`jackson-datatype-jsr310` dahil). Lombok bağımlılığı yoktur; tüm DTO'lar Java 17 `record` yapısındadır. |
| DI / Framework | Spring Boot, Micronaut, Quarkus ile constructor injection uyumlu `IzmirDataClient` arayüzü. |
| Kimlik Doğrulama | Gerekmez. Belediye sunucuları IP bazlı hız sınırı uygulayabilir. |

### Dokümantasyon

| Belge | İçerik |
| :--- | :--- |
| [Servisler Listesi](docs/SERVICES.md) | Tüm belediye servis ad alanları ve uç nokta referansı. |
| [Yol Haritası](ROADMAP.md) | Planlanan sürüm hedefleri. |
| [Değişiklik Günlüğü](CHANGELOG.md) | Release Please tarafından yönetilen sürüm geçmişi. |
| [Geliştirici Rehberi](AGENTS.md) | Mimari, biçimlendirme (Spotless/Checkstyle) ve test kuralları. |
| [Web Sitesi](https://izmir-open-data.github.io/izmir-open-data-java/) | SDK tanıtım ve hızlı başlangıç sayfası. |

---

## İçindekiler

- [Bir Bakışta](#bir-bakışta)
- [Sistem Mimarisi](#sistem-mimarisi)
- [Kurulum](#kurulum)
- [Hızlı Başlangıç](#hızlı-başlangıç)
  - [1. Senkron ve Asenkron Belediye Servisleri](#1-senkron-ve-asenkron-belediye-servisleri)
  - [2. CKAN v3 Kataloğu ve CkanQueryBuilder](#2-ckan-v3-kataloğu-ve-ckanquerybuilder)
  - [3. Önbellek, Yeniden Deneme ve Zaman Aşımı](#3-önbellek-yeniden-deneme-ve-zaman-aşımı)
  - [4. GeoJSON Dönüştürücü ve Sağlık Kontrolü](#4-geojson-dönüştürücü-ve-sağlık-kontrolü)
- [Servis Ad Alanları](#servis-ad-alanları)
- [Proje Dizin Yapısı](#proje-dizin-yapısı)
- [Geliştirme ve Test](#geliştirme-ve-test)
- [Teknik Sıkça Sorulan Sorular (FAQ)](#teknik-sıkça-sorulan-sorular-faq)
- [Katkıda Bulunma ve Lisans](#katkıda-bulunma-ve-lisans)

---

## Sistem Mimarisi

```mermaid
flowchart LR
    App["Java / Spring Uygulaması"] --> Builder["IzmirDataClientBuilder"]
    Builder --> Facade["IzmirDataClient (31 Servis)"]
    Facade --> Api["ApiClient (OkHttp3 + Jackson)"]
    Api --> Cache["MemoryCache (TTL / FIFO)"]
    Api --> Retry["RetryInterceptor (Jitter + Retry-After)"]
    Api --> Guard["SSRF / Path Traversal Koruması"]
    Guard --> OpenAPI["openapi.izmir.bel.tr/api"]
    Guard --> CKAN["acikveri.bizizmir.com/api/3/action"]
```

---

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
    implementation("com.atacan.izmir.opendata:izmir-open-data-java:1.1.0")
}
```

### Maven

```xml
<repositories>
    <repository>
        <id>github</id>
        <url>https://maven.pkg.github.com/izmir-open-data/izmir-open-data-java</url>
    </repository>
</repositories>

<dependencies>
    <dependency>
        <groupId>com.atacan.izmir.opendata</groupId>
        <artifactId>izmir-open-data-java</artifactId>
        <version>1.1.0</version>
    </dependency>
</dependencies>
```

### Kaynak Koddan Yerel Kurulum

```bash
git clone https://github.com/izmir-open-data/izmir-open-data-java.git
cd izmir-open-data-java
./gradlew publishToMavenLocal
```

---

## Hızlı Başlangıç

### 1. Senkron ve Asenkron Belediye Servisleri

```java
import com.atacan.izmir.opendata.IzmirDataClient;
import com.atacan.izmir.opendata.IzmirDataClientBuilder;

IzmirDataClient client = IzmirDataClientBuilder.builder().build();

// Senkron kullanım (Nöbetçi Eczaneler)
var eczaneler = client.eczaneler().getNobetciList();
System.out.println("Nöbetçi eczane sayısı: " + eczaneler.size());

// Asenkron kullanım (ESHOT Hatları)
client.eshot()
    .getHatlarAsync()
    .thenAccept(hatlar -> System.out.println("ESHOT hat sayısı: " + hatlar.size()))
    .join();
```

### 2. CKAN v3 Kataloğu ve CkanQueryBuilder

```java
// 260+ veri seti arasında arama
var katalog = client.ckan().searchPackages("otopark", 10, 0);
System.out.println("Toplam veri seti: " + katalog.count());

// Akıcı Datastore sorgusu
var kayitlar = client.ckan()
    .query("RESOURCE_UUID")
    .where("ILCE", "KONAK")
    .sort("_id", "desc")
    .page(1, 25)
    .execute();
System.out.println("Kayıt sayısı: " + kayitlar.records().size());
```

### 3. Önbellek, Yeniden Deneme ve Zaman Aşımı

```java
import com.atacan.izmir.opendata.retry.RetryConfig;
import java.time.Duration;

IzmirDataClient resilientClient = IzmirDataClientBuilder.builder()
    .timeout(Duration.ofSeconds(15))
    .cache(Duration.ofMinutes(5), 500)
    .retry(RetryConfig.defaults())
    .build();

var liste = resilientClient.bisim().getIstasyonList();
resilientClient.clearCache();
```

### 4. GeoJSON Dönüştürücü ve Sağlık Kontrolü

```java
import com.atacan.izmir.opendata.geojson.GeoJsonConverter;
import java.util.List;
import java.util.Map;

var geoJson = GeoJsonConverter.toFeatureCollection(
    List.of(Map.of("Adi", "Örnek Nokta", "LokasyonX", "38,4192", "LokasyonY", "27,1287"))
);
System.out.println("GeoJSON tipi: " + geoJson.get("type"));

// Upstream servis erişilebilirlik ve gecikme raporu
var report = client.checkHealth();
System.out.println("Genel durum: " + report.overallStatus());
```

---

## Servis Ad Alanları

| Kategori | Ad Alanları |
| :--- | :--- |
| Ulaşım ve Hareketlilik | `eshot()`, `izban()`, `metro()`, `tramvay()`, `vapur()`, `tren()`, `bisim()`, `taksi()`, `otopark()`, `trafik()`, `izmirimkart()` |
| Sağlık ve Acil Durum | `eczaneler()`, `saglik()`, `afetler()` |
| Kültür, Eğitim ve Rekreasyon | `etkinlikler()`, `kutuphane()`, `egitim()`, `spor()`, `plaj()`, `tarihi()` |
| Kentsel Yaşam ve Altyapı | `izsu()`, `iklim()`, `cografi()`, `pazarlar()`, `sosyal()`, `kamu()`, `muhtarliklar()`, `hizmet()`, `iztek()`, `wizmirnet()` |
| Açık Veri Portalı | `ckan()` (`listPackages`, `searchPackages`, `getPackage`, `searchDatastore`, `query`, `listOrganizations`) |

Tüm uç noktaların ayrıntılı listesi için [docs/SERVICES.md](docs/SERVICES.md) belgesine bakın.

---

## Proje Dizin Yapısı

```text
izmir-open-data-java/
├── config/checkstyle/        # Checkstyle kuralları
├── docs/                     # SERVICES.md referansı
├── site/                     # GitHub Pages dokümantasyon sitesi
├── src/main/java/com/atacan/izmir/opendata/
│   ├── cache/                # CacheProvider, MemoryCache
│   ├── client/               # ApiClient (OkHttp3, Jackson, CKAN, SSRF guard)
│   ├── exception/            # IzmirApiException, IzmirNetworkException
│   ├── geojson/              # GeoJsonConverter
│   ├── monitoring/           # HealthChecker, HealthReport, ProbeResult, HealthStatus
│   ├── retry/                # RetryConfig, RetryInterceptor
│   ├── service/              # 31 servis ad alanı (ckan dahil)
│   ├── IzmirDataClient.java
│   ├── IzmirDataClientBuilder.java
│   └── IzmirDataClientImpl.java
└── src/test/java/            # 34 JUnit 5 + OkHttp MockWebServer test sınıfı
```

---

## Geliştirme ve Test

```bash
# Google Java Format (Spotless) ve Checkstyle denetimi
./gradlew spotlessCheck checkstyleMain checkstyleTest

# Biçimlendirme hatalarını otomatik düzeltme
./gradlew spotlessApply

# Çevrimdışı JUnit 5 + MockWebServer testleri
./gradlew test

# Canlı belediye API entegrasyon testleri
./gradlew liveTest
```

---

## Teknik Sıkça Sorulan Sorular (FAQ)

- **Lombok gerekiyor mu?** Hayır. Tüm modeller Java 17 `record` yapısıyla yazılmıştır ve ek derleme eklentisi gerektirmez.
- **Önbellek iş parçacığı güvenli mi?** Evet. `MemoryCache` senkronize erişimle çalışır; süre dolumu (TTL) ve kapasite sınırı (FIFO) eşzamanlı çağrılarda güvenlidir.
- **Mevcut 30 servisi kullanan kodum geriye dönük uyumlu mu?** Evet. Yeni `ckan()`, `cache()`, `retry()` ve `checkHealth()` özellikleri tamamen eklemelidir; mevcut imzalar korunmuştur.

---

## Katkıda Bulunma ve Lisans

Katkı kuralları için [organizasyon katkı rehberine](https://github.com/izmir-open-data/.github/blob/main/CONTRIBUTING.md), güvenlik bildirimleri için [güvenlik politikasına](https://github.com/izmir-open-data/.github/blob/main/SECURITY.md) bakın.

Bu proje [Apache-2.0](LICENSE) lisansı ile dağıtılmaktadır. İzmir Büyükşehir Belediyesi ile resmi bağlantısı bulunmayan bağımsız açık kaynak projesidir.
