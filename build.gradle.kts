plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("io.cucumber:cucumber-java:7.34.9")
    testImplementation("io.cucumber:gherkin:36.1.0")
    testImplementation("org.seleniumhq.selenium:selenium-java:4.54.0")
}

tasks.test {
    useJUnitPlatform()
}