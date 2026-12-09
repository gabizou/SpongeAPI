plugins {
    `java-library`
}

description = "Minecraft content shared by every Minecraft version this core major supports"

val javaTarget: String by project

base {
    archivesName.set("spongeapi-content-shared")
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(javaTarget.toInt()))
    withSourcesJar()
}

dependencies {
    api(project(":"))
    compileOnly(libs.errorprone.annotations)
    annotationProcessor(libs.eventImplGen.processor)
}

tasks {
    compileJava {
        options.release.set(javaTarget.toInt())
        // Event implementations and ContentEventFactory, regenerated on every build and ignored by git.
        // The processor only runs when something in the compilation carries one of its annotations:
        // a leaf content event does (see fixups.py). Excluded folders mirror core's; event-impl-gen only inherits an
        // exclusion through packages that exist, so content/event/cause/entity is listed too (content/event/cause has
        // no classes of its own, unlike core's event/cause).
        options.generatedSourceOutputDirectory.set(file("src/main/generated"))
        options.compilerArgs.addAll(listOf(
            "-AeventGenInclusiveFolders=org/spongepowered/api/content/event",
            "-AeventGenExclusiveFolders=org/spongepowered/api/content/event/cause,org/spongepowered/api/content/event/cause/entity,org/spongepowered/api/content/event/filter,org/spongepowered/api/content/event/impl,org/spongepowered/api/content/event/lifecycle",
            "-AeventGenFactory=org.spongepowered.api.content.event.ContentEventFactory",
        ))
    }
}
