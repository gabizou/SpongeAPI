plugins {
    `java-library`
}

description = "Minecraft 26.1 content: generated catalogs and what only 26.1 has"

val javaTarget: String by project
val minecraftVersion = "26.1"

// <minecraft version>-<core version>: content compiled against one core major may not link against the next.
version = "$minecraftVersion-${rootProject.version}"

base {
    archivesName.set("spongeapi-content")
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(javaTarget.toInt()))
    withSourcesJar()
}

sourceSets {
    main {
        java {
            // Output of the impl's :generator:generateApiData, committed so the diffs are reviewable.
            srcDir("src/main/catalog")
        }
    }
}

dependencies {
    api(project(":content:shared"))
    compileOnly(libs.errorprone.annotations)
}

tasks {
    compileJava {
        options.release.set(javaTarget.toInt())
    }
    jar {
        manifest {
            attributes("Minecraft-Version" to minecraftVersion)
        }
    }
}
