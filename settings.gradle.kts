pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        // Google's mirror of Maven Central (maven-central.storage-download.googleapis.com).
        // The sandbox egress proxy blocks repo.maven.apache.org and plugins.gradle.org,
        // so plugin markers and libraries resolve from this mirror instead.
        maven { url = uri("https://maven-central.storage-download.googleapis.com/maven2") }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        // Same Maven Central mirror as above (proxy blocks repo.maven.apache.org).
        maven { url = uri("https://maven-central.storage-download.googleapis.com/maven2") }
        mavenCentral()
        mavenLocal()
        maven { url = java.net.URI("https://jitpack.io") }
    }
}

rootProject.name = "OpenStream"
include(":app")
