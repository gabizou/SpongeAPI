plugins {
    `java-platform`
}

description = "Versions of core, content and incubating that belong together"

base {
    archivesName.set("spongeapi-bom")
}

dependencies {
    constraints {
        api(project(":"))
        api(project(":content:shared"))
        api(project(":content:minecraft-26.4"))
        api(project(":incubating"))
    }
}
