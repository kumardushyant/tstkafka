import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
	kotlin("jvm") version "2.5.0"
	kotlin("plugin.spring") version "2.5.0"
	id("org.springframework.boot") version "3.3.7"
	id("io.spring.dependency-management") version "1.1.7"
}

group = "tut.dushyant.kafka"
version = "0.0.1-SNAPSHOT"

configurations {
	compileOnly {
		extendsFrom(configurations.annotationProcessor.get())
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation("org.springframework.boot:spring-boot-starter-webflux")
	implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
	implementation("io.projectreactor.kotlin:reactor-kotlin-extensions")
	implementation("org.jetbrains.kotlin:kotlin-reflect")
	implementation("org.jetbrains.kotlinx:kotlinx-coroutines-reactor")
	implementation("org.springframework.kafka:spring-kafka")
	implementation("org.springframework.boot:spring-boot-starter-actuator")
	developmentOnly("org.springframework.boot:spring-boot-devtools")
	testImplementation("org.springframework.boot:spring-boot-starter-test")
	testImplementation("io.projectreactor:reactor-test")
	testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
	testImplementation("org.springframework.kafka:spring-kafka-test")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
	implementation(kotlin("stdlib-jdk8"))

	// Implementation for consuming aws iam auth
	implementation("software.amazon.msk:aws-msk-iam-auth:2.2.0")
}

val javaRelease = 21

tasks.withType<JavaCompile>().configureEach {
	options.release.set(javaRelease)
}

kotlin {
	compilerOptions {
		jvmTarget.set(JvmTarget.fromTarget(javaRelease.toString()))
		freeCompilerArgs.addAll("-Xjsr305=strict", "-Xjdk-release=$javaRelease")
	}
}

tasks.withType<Test> {
	useJUnitPlatform()
}

