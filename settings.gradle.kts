rootProject.name = "nullb-farmersdelight"

dependencyResolutionManagement {
    repositories {
        mavenCentral()
        maven("https://papermc.io/repo/repository/maven-public/")
        maven("https://repo.xenondevs.xyz/releases/")
    }
    versionCatalogs {
        create("libs") {
//            from("xyz.xenondevs.nova:catalog:0.24.0-alpha.1") // TODO: change to this when updating to a newer Nova version.
            from("xyz.xenondevs.nova:catalog:0.22.3")
        }
    }
}

pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
        maven("https://papermc.io/repo/repository/maven-public/")
        maven("https://repo.xenondevs.xyz/releases/")
    }
}
