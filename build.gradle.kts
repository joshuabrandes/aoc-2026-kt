plugins {
    kotlin("jvm") version "2.4.21"
}

group = "net.joshuabrandes"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

val aocVersion = "1.1.2"

dependencies {
    implementation("com.toldoven.aoc:aoc-kotlin-notebook:$aocVersion")
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(25)
}

tasks.test {
    useJUnitPlatform()
}