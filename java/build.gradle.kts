plugins {
    id("java")
    id("org.springframework.boot") version "3.2.0"
    id("io.spring.dependency-management") version "1.1.4"
}

group = "com.example"
gradle
version = "0.0.1-SNAPSHOT"

java {
    sourceCompatibility = JavaVersion.VERSION_17
}

configurations {
    compileOnly {
        extendsFrom(configurations.annotationProcessor.get())
    }
}

repositories {
    mavenCentral()
    maven { url = uri("https://repo.spring.io/milestone") }
    maven { url = uri("https://repo.spring.io/snapshot") }
}

dependencies {
    // Spring Boot starters
    implementation("org.springframework.boot:spring-boot-starter")
    implementation("org.springframework.boot:spring-boot-starter-web")
    
    // Spring AI
    implementation("org.springframework.ai:spring-ai-openai-spring-boot-starter:1.0.0-M3")
    
    // OpenAI SDK
    implementation("com.openai:openai-java:4.8.0")

    // AI Guard SDK
    implementation("com.datadoghq:dd-trace-api:1.41.0")
}

tasks.withType<Test> {
    useJUnitPlatform()
}
