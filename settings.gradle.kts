// ─────────────────────────────────────────────
//  settings.gradle.kts
//  ────────────────────
//  Defines:
//  1. Where Gradle downloads libraries from (repositories)
//  2. Project name
//  3. Which sub-modules to include (:app)
// ─────────────────────────────────────────────

pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "ElectraGuide"
include(":app")
