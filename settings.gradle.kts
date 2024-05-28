@file:Suppress("UnstableApiUsage")

rootProject.name = "kotlin-wasm-compose-template"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    val kotlinRepoUrl: String? = providers.gradleProperty("kotlin_repo_url").orNull

    repositories {
        google()
        gradlePluginPortal()
        mavenCentral()

        kotlinRepoUrl?.also { maven(it) }
    }
}

dependencyResolutionManagement {
    val kotlinVersion: String? = providers.gradleProperty("kotlin_version").orNull
    val kotlinRepoUrl: String? = providers.gradleProperty("kotlin_repo_url").orNull

    versionCatalogs {
        create("libs") {
            kotlinVersion?.let {
                version("kotlin", it)
            }
        }
    }

    repositories {
        google()
        mavenCentral()

        kotlinRepoUrl?.also { maven(it) }
    }
}

include(":androidApp")
include(":desktopApp")
include(":webApp")
include(":shared")