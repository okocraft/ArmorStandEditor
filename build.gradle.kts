plugins {
    alias(libs.plugins.paperNms)
}

repositories {
    mavenCentral()
}

paperPlugin {
    paper(libs.platform.paper)
    jarName = "ArmorStandEditor-${project.version}"
}

tests {
    junit(libs.junit.bom)
    mockito(libs.mockito)
}

dependencies {
    implementation(libs.mcmsgdef)

    testImplementation(libs.slf4j.api)
    testRuntimeOnly(libs.slf4j.simple)
}

tasks {
    test {
        systemProperty("org.slf4j.simpleLogger.cacheOutputStream", "true")
        systemProperty("junit.jupiter.extensions.autodetection.enabled", "true")
    }
    shadowJar {
        minimize()
    }
}
