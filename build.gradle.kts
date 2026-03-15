plugins {
    kotlin("jvm") version "1.9.0"
    application
}

application {
    mainClass.set("RailwayKt")
}

tasks.withType<JavaExec>().configureEach {
    standardInput = System.`in`
}

repositories {
    mavenCentral()
}
