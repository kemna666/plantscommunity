plugins {
	java
	id("org.springframework.boot") version "3.5.6"
	id("io.spring.dependency-management") version "1.1.7"
}

group = "com.plantscommunity"
version = "0.0.1-SNAPSHOT"
description = "plants_backend"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(21)
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation("org.springframework.boot:spring-boot-starter-data-jdbc")
	implementation("org.springframework.boot:spring-boot-starter-data-jpa")
	implementation("org.springframework.boot:spring-boot-starter-jdbc")
	implementation("org.mybatis.spring.boot:mybatis-spring-boot-starter:3.0.5")
	developmentOnly("org.springframework.boot:spring-boot-devtools")
	developmentOnly("org.springframework.boot:spring-boot-docker-compose")
	runtimeOnly("org.postgresql:postgresql")
	testImplementation("org.springframework.boot:spring-boot-starter-test")
	testImplementation("org.mybatis.spring.boot:mybatis-spring-boot-starter-test:3.0.5")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    compileOnly("jakarta.servlet:jakarta.servlet-api:6.1.0")
    implementation("com.alibaba.fastjson2:fastjson2:2.0.59")
    // https://mvnrepository.com/artifact/javax.servlet/javax.servlet-api
    compileOnly("javax.servlet:javax.servlet-api:4.0.1")
    // 使用与Spring Boot兼容的Spring Security版本
    implementation("org.springframework.boot:spring-boot-starter-security")
    // JWT support
    implementation("io.jsonwebtoken:jjwt:0.9.1")
    // 添加JAXB依赖以解决Java 11+中缺少的类
    implementation("javax.xml.bind:jaxb-api:2.3.1")
    implementation("org.glassfish.jaxb:jaxb-runtime:2.3.1")
    // Web support
    implementation("org.springframework.boot:spring-boot-starter-web")

    // Jackson support
    implementation("com.fasterxml.jackson.core:jackson-databind")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310")
    // https://mvnrepository.com/artifact/com.fasterxml.jackson.core/jackson-annotations
    implementation("com.fasterxml.jackson.core:jackson-annotations:2.20")
}

tasks.withType<Test> {
	useJUnitPlatform()
}