plugins {
    `java-library`
}

description = "Minecraft 26.4 mechanics with no stability guarantee until they move into content or core"

val javaTarget: String by project
val minecraftVersion = "26.4"

version = "$minecraftVersion-${rootProject.version}"

base {
    archivesName.set("spongeapi-incubating")
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(javaTarget.toInt()))
    withSourcesJar()
}

dependencies {
    api(project(":content:minecraft-$minecraftVersion"))
    compileOnly(libs.errorprone.annotations)
    annotationProcessor(libs.eventImplGen.processor)
}

tasks {
    compileJava {
        options.release.set(javaTarget.toInt())
        options.generatedSourceOutputDirectory.set(file("src/main/generated"))
        options.compilerArgs.addAll(listOf(
            "-AeventGenInclusiveFolders=org/spongepowered/api/incubating/event",
            "-AeventGenFactory=org.spongepowered.api.incubating.event.IncubatingEventFactory",
        ))
    }
}
