plugins {
    id("java")
    id("maven-publish")
    id("com.diffplug.spotless") version "6.25.0"
    id("checkstyle")
}

group = "com.atacanymc.izmir.opendata"
version = "1.0.0-SNAPSHOT"

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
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