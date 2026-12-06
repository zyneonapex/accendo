plugins {
    id("java")
    id("application")
    id("com.gradleup.shadow") version "9.6.1"
}

group = "com.zyneonstudios.apex"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("tools.jackson.core:jackson-databind:3.3.0")
}

tasks.shadowJar {
    mergeServiceFiles()
    archiveClassifier.set("")
}
