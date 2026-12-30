pluginManagement {
    includeBuild("../sculptor")
    repositories {
        gradlePluginPortal()
        mavenCentral {
            mavenContent { releasesOnly() }
        }
        maven("https://repo.papermc.io/repository/maven-snapshots/") {
            mavenContent { snapshotsOnly() }
        }
        maven("https://repo.papermc.io/repository/maven-releases/") {
            mavenContent { releasesOnly() }
        }
    }
}

// Sets up the projects in versions/, and the tasks for managing them
plugins {
    id("io.papermc.sculptor") version "3.0.0"
}

rootProject.name = "mache"
