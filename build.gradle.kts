group = "kc.nullblank"
version = "1.2-unstable"

plugins {
    alias(libs.plugins.kotlin)
    alias(libs.plugins.nova)
}

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://repo.xenondevs.xyz/releases/")
}

dependencies {
    implementation(libs.nova)
}

addon {
    name = project.name.replaceFirstChar(Char::uppercase)
    version = project.version.toString()
    main = "kc.nullblank.customcontent.KCCustomNovaAddon"
    
    // output directory for the generated addon jar is read from the "outDir" project property (-PoutDir="...")
    val outDir = project.findProperty("outDir")
    if (outDir is String)
        destination = File(outDir)
}

tasks.named("build") {
    dependsOn("addonJar")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}
