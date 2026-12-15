rootProject.name = "compose-order-desk-demo"

pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    // Downloads a missing JDK (17 to build, 25 for the desktop app) instead of failing.
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}

include(":lagoon-compose", ":shared", ":androidApp", ":desktopApp")
