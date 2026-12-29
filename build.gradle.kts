plugins {
    id("java")
    id("maven-publish")
    id("signing")
    id("com.diffplug.spotless") version "6.25.0"
    id("checkstyle")
}

group = "com.atacan.izmir.opendata"
val refName = System.getenv("GITHUB_REF_NAME") ?: "1.0.0-SNAPSHOT"
version = if (refName.startsWith("v")) refName.substring(1) else refName

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
    withSourcesJar()
    withJavadocJar()
}

repositories {
    mavenCentral()
}

val okhttpVersion = "4.12.0"
val jacksonVersion = "2.16.1"
val slf4jVersion = "2.0.12"

dependencies {
    // HTTP Client
    implementation("com.squareup.okhttp3:okhttp:$okhttpVersion")
    
    // JSON
    implementation("com.fasterxml.jackson.core:jackson-databind:$jacksonVersion")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310:$jacksonVersion")
    
    // Logging
    implementation("org.slf4j:slf4j-api:$slf4jVersion")

    // Testing
    testImplementation("com.squareup.okhttp3:mockwebserver:$okhttpVersion")
    testImplementation(platform("org.junit:junit-bom:5.10.2"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform {
        excludeTags("live")
    }
    testLogging {
        showStandardStreams = true
    }
}

tasks.register<Test>("liveTest") {
    description = "Runs live API tests against the real İzmir Open Data servers"
    group = "verification"
    useJUnitPlatform {
        includeTags("live")
    }
    testLogging {
        showStandardStreams = true
    }
}

spotless {
    java {
        googleJavaFormat()
    }
}

checkstyle {
    toolVersion = "10.12.5"
    configFile = file("config/checkstyle/checkstyle.xml")
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])

            pom {
                name.set("Izmir Open Data Java SDK")
                description.set("Asynchronous Java Client for Izmir Metropolitan Municipality Open Data Portal")
                url.set("https://github.com/izmir-open-data/izmir-open-data-java")

                licenses {
                    license {
                        name.set("The Apache License, Version 2.0")
                        url.set("http://www.apache.org/licenses/LICENSE-2.0.txt")
                    }
                }

                developers {
                    developer {
                        id.set("atacanymc")
                        name.set("Ata Can")
                    }
                }

                scm {
                    connection.set("scm:git:git://github.com/izmir-open-data/izmir-open-data-java.git")
                    developerConnection.set("scm:git:ssh://github.com:izmir-open-data/izmir-open-data-java.git")
                    url.set("https://github.com/izmir-open-data/izmir-open-data-java/")
                }
            }
        }
    }

    repositories {
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/izmir-open-data/izmir-open-data-java")
            credentials {
                username = System.getenv("GITHUB_ACTOR")
                password = System.getenv("GITHUB_TOKEN")
            }
        }
    }
}

signing {
    val signingKey = System.getenv("GPG_SIGNING_KEY")
    val signingPassword = System.getenv("GPG_SIGNING_PASSWORD")
    if (signingKey != null && signingPassword != null) {
        useInMemoryPgpKeys(signingKey, signingPassword)
        sign(publishing.publications["mavenJava"])
    } else {
        println("ℹ️ GPG_SIGNING_KEY or GPG_SIGNING_PASSWORD not set. Artifacts will NOT be signed.")
    }
}

tasks.withType<Javadoc> {
    options {
        this as StandardJavadocDocletOptions
        addStringOption("Xdoclint:none", "-quiet")
    }
}