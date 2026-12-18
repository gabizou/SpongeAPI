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

val taglet: Configuration by configurations.creating

dependencies {
    taglet(project(":javadoc-taglet"))
}

tasks {
    compileJava {
        options.release.set(javaTarget.toInt())
    }
    // What each supported version's content has: its types and key fields, for the javadoc taglet's cross-version links
    val contentManifest = register("contentManifest") {
        val versionModules = rootProject.subprojects.filter { it.path.startsWith(":content:minecraft-") }
        val sharedDir = project(":content:shared").projectDir
        val outDir = layout.buildDirectory.dir("content-manifest")
        inputs.files(versionModules.map { it.fileTree("src/main") }, project(":content:shared").fileTree("src/main"))
        outputs.dir(outDir)
        doLast {
            val keyField = Regex("""public static final [^;=]*?\b(\w+)\s*=""")
            outDir.get().asFile.apply { deleteRecursively(); mkdirs() }
            versionModules.forEach { module ->
                val lines = sortedSetOf<String>()
                listOf(sharedDir, module.projectDir).forEach { dir ->
                    listOf("src/main/java", "src/main/catalog").map { File(dir, it) }.filter { it.isDirectory }.forEach { root ->
                        root.walkTopDown().filter { it.isFile && it.name.endsWith(".java") && it.name != "package-info.java" }
                            .forEach { file ->
                                lines += file.relativeTo(root).path.removeSuffix(".java").replace(File.separatorChar, '.')
                                if (file.name == "ContentKeys.java" || file.name == "MinecraftKeys.java") {
                                    keyField.findAll(file.readText()).forEach { lines += file.name.removeSuffix(".java") + "#" + it.groupValues[1] }
                                }
                            }
                    }
                }
                File(outDir.get().asFile, module.path.removePrefix(":content:minecraft-") + ".txt").writeText(lines.joinToString("\n") + "\n")
            }
        }
    }
    // The javadoc published for this Minecraft version: core, the shared content and this version's content in one
    // run, so @contentType on a core type can link its content companion
    register<Javadoc>("contentJavadoc") {
        description = "Javadoc for core, content:shared and Minecraft $minecraftVersion together"
        group = "documentation"
        val main = sourceSets.main.get()
        source(rootProject.extensions.getByType<SourceSetContainer>()["main"].allJava)
        source(project(":content:shared").extensions.getByType<SourceSetContainer>()["main"].allJava)
        // a package split between shared and this version has a package-info in both; one run takes one
        val shared = project(":content:shared")
        source(main.allJava.matching {
            exclude { it.name == "package-info.java" && shared.file("src/main/java/" + it.relativePath.pathString).exists() }
        })
        classpath = main.compileClasspath
        setDestinationDir(layout.buildDirectory.dir("docs/contentJavadoc").get().asFile)
        dependsOn(taglet, contentManifest)
        inputs.files(contentManifest) // a changed manifest means different links
        // the other supported versions' javadoc, named like indra-crossdoc names it (base + artifactId + version)
        val versions = rootProject.subprojects.map { it.path }.filter { it.startsWith(":content:minecraft-") }
            .map { it.removePrefix(":content:minecraft-") }.sorted()
        val publishRoot = providers.gradleProperty("javadocPublishRoot").get()
        (options as StandardJavadocDocletOptions).apply {
            taglets(
                "org.spongepowered.javadoc.taglet.ContentTypeTaglet",
                "org.spongepowered.javadoc.taglet.ContentInheritedTaglet",
                "org.spongepowered.javadoc.taglet.ContentKeyTaglet"
            )
            tagletPath(*taglet.files.toTypedArray())
            jFlags(
                "-Dsponge.content.current=$minecraftVersion",
                "-Dsponge.content.coordinate=org.spongepowered:sponge-content-mc$minecraftVersion:${rootProject.version}",
                "-Dsponge.content.manifests=${layout.buildDirectory.dir("content-manifest").get().asFile}",
                "-Dsponge.content.versions=${versions.joinToString(",")}",
                "-Dsponge.content.javadocUrl=${publishRoot}sponge-content-mc{mc}/${rootProject.version}/",
                // local or published links to the other versions (set up in the root build)
                "-Dsponge.content.linkMode=${rootProject.extra["contentJavadocLinks"]}",
                "-Dsponge.content.localDocs=${rootProject.extra["contentLocalDocs"]}",
                "-Dsponge.content.localVersions=${rootProject.extra["contentLocalVersions"]}",
                "-Dsponge.content.outputDir=${layout.buildDirectory.dir("docs/contentJavadoc").get().asFile}"
            )
            tags("apiNote:a:API Note:", "implSpec:a:Implementation Requirements:", "implNote:a:Implementation Note:")
            addBooleanOption("quiet", true)
        }
    }
    jar {
        manifest {
            attributes("Minecraft-Version" to minecraftVersion)
        }
    }
}
