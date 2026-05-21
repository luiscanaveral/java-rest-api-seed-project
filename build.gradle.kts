import net.ltgt.gradle.errorprone.errorprone


plugins {
	java
	jacoco
	id("org.springframework.boot") version "3.5.7"
	id("io.spring.dependency-management") version "1.1.7"

	 // ---- Code Quality Plugins ----
    id("com.diffplug.spotless") version "6.25.0"
    id("pmd")
    id("com.github.spotbugs") version "6.0.22"
    id("checkstyle")
    id("net.ltgt.errorprone") version "3.1.0"
    id("org.sonarqube") version "5.1.0.4882"
}

group = "com.lcanaveral"
version = "0.0.1-SNAPSHOT"
description = "Demo project for Spring Boot"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(21)
	}
}

configurations {
	compileOnly {
		extendsFrom(configurations.annotationProcessor.get())
	}
}

repositories {
	mavenCentral()
}

dependencies {
	
	implementation("org.springframework.boot:spring-boot-starter-web")
	// Lombok
	compileOnly("org.projectlombok:lombok")
	annotationProcessor("org.projectlombok:lombok")
	
	developmentOnly("org.springframework.boot:spring-boot-devtools")
	
	testImplementation("org.springframework.boot:spring-boot-starter-test")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")

	errorprone("com.google.errorprone:error_prone_core:2.29.2")

	// JPA, driver and migration
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    runtimeOnly("org.postgresql:postgresql")
    implementation("org.flywaydb:flyway-core")
	//Test Containers
	//Test Containers - Removed in favor of H2
	testRuntimeOnly("com.h2database:h2")
}

tasks.withType<Test> {
	useJUnitPlatform()
}

// ---- Code Quality ----

// --- Spotless ---
spotless {
    java {
        googleJavaFormat("1.22.0").style("GOOGLE")
        trimTrailingWhitespace()
        endWithNewline()
    }
}

// --- PMD ---
pmd {
    toolVersion = "6.55.0"
    isConsoleOutput = true
    ruleSets = emptyList()
    ruleSetFiles = files("$projectDir/.code-quality-settings/pmd-ruleset.xml")
}
tasks.withType<Pmd>().configureEach {
    // enabled = false // Removed manual run only restriction, managed via tasks
}

// --- SpotBugs ---
tasks.withType<com.github.spotbugs.snom.SpotBugsTask>().configureEach {
    reports.create("html") {
        required.set(true)
        outputLocation.set(layout.buildDirectory.file("reports/spotbugs/${name}.html"))
    }
    reports.create("xml") {
        required.set(false)
    }

    // Optional tuning
    effort.set(com.github.spotbugs.snom.Effort.MAX)
    reportLevel.set(com.github.spotbugs.snom.Confidence.LOW)
    //ignoreFailures.set(false)
}

// --- Checkstyle ---
checkstyle {
    toolVersion = "10.17.0"
    configFile = file("$projectDir/.code-quality-settings/checkstyle.xml")
    isIgnoreFailures = false
}

// --- Error Prone ---
tasks.withType<JavaCompile>().configureEach {
    options.errorprone {
        isEnabled.set(true)
        disableWarningsInGeneratedCode.set(true)
        allErrorsAsWarnings.set(false)

        // You can disable or enable real checks by name
        disable("EqualsIncompatibleType") // Example
        disable("MissingOverride")
    }
}

// --- SonarQube ---
sonarqube {
    properties {
        property("sonar.projectKey", "com.lcanaveral:JavaRestApiSeedProject")
        property("sonar.projectName", "Java REST API Seed Project")
        property("sonar.host.url", "http://localhost:9000")
        property("sonar.sourceEncoding", "UTF-8")
        property("sonar.java.coveragePlugin", "jacoco")
    }
}

// --- Unified Lint Task ---
// --- Unified Lint Task ---
tasks.register("lint") {
    group = "verification"
    description = "Run fast static analysis tools (Spotless)"
    dependsOn("spotlessCheck")
}

tasks.register("deepLint") {
    group = "verification"
    description = "Run all static analysis tools (Spotless, PMD, Checkstyle, SpotBugs)"
    dependsOn("spotlessCheck", "pmdMain", "checkstyleMain", "spotbugsMain")
}