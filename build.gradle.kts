plugins {
    java
    id("io.qameta.allure") version "3.0.2"
}

repositories {
    mavenCentral()
}

val allureVersion = "2.29.0"

dependencies {
    testImplementation(platform("io.qameta.allure:allure-bom:$allureVersion"))
    testImplementation("io.qameta.allure:allure-junit5")
    testImplementation("io.qameta.allure:allure-rest-assured")
    testImplementation("io.rest-assured:rest-assured:5.5.0")
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.3")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.11.3")
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(17)
    }
}

allure {
    version.set(allureVersion)
    adapter {
        frameworks {
            junit5 {
                enabled.set(true)
            }
        }
    }
    report {
        dependsOnTests.set(true)
    }
}

tasks.test {
    useJUnitPlatform()
    systemProperty("baseUrl", System.getProperty("baseUrl") ?: "")
}
