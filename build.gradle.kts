plugins {
    java
    `maven-publish`
}

group = "be.kdg.java"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("io.github.classgraph:classgraph:4.8.184")
    implementation("org.antlr:antlr4-runtime:4.13.2")

    implementation("org.slf4j:slf4j-api:2.0.9")
    implementation("ch.qos.logback:logback-classic:1.4.11")

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

tasks.test {
    useJUnitPlatform()
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])
            groupId = "be.kdg.java"
            artifactId = "hugo-spring-framework"
            version = "1.0-SNAPSHOT"
        }
    }
}
