rootProject.name = "SpongeAPI"

pluginManagement {
    repositories {
        maven("https://repo.spongepowered.org/repository/maven-public") {
            name = "sponge"
        }
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version ("0.8.0")
}

dependencyResolutionManagement {
    repositoriesMode = RepositoriesMode.FAIL_ON_PROJECT_REPOS
    pluginManagement.repositories.forEach(repositories::add)
}

// The root project is core (org.spongepowered:spongeapi). Content is split per Minecraft version, with what every
// supported version has in common in content:shared; incubating holds mechanics that have no stability guarantee yet.
include("content:shared")
include("content:minecraft-26.4")
include("content:minecraft-26.3")
include("content:minecraft-26.2")
include("content:minecraft-26.1")
include("incubating")
include("bom")
// build-only: the javadoc taglet behind @contentType, never published
include("javadoc-taglet")
