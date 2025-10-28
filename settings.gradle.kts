pluginManagement {
    repositories {
        // Defines the Google repository, specifying that only Android/Google related groups are included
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

    // CRUCIAL: This block forces the specific version of the secrets-gradle-plugin
    resolutionStrategy {
        eachPlugin {
            if (requested.id.id == "com.google.android.libraries.mapsplatform.secrets-gradle-plugin") {
                useModule("com.google.android.libraries.mapsplatform.secrets-gradle-plugin:secrets-gradle-plugin:2.0.1")
            }
        }
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "GoogleMaps"
include(":app")

