plugins {
    id("java")
    id("maven-publish")
}

group = "com.atacan.izmir.opendata"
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
    useJUnitPlatform()
}