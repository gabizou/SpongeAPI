plugins {
    java
}

description = "Build-only javadoc taglet: links each core type to its content companion. Never published."

val javaTarget: String by project

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(javaTarget.toInt()))
}
