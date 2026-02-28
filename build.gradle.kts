plugins {
    id("java")
}

// Group name for your project
group = "com.github.skriptdev"
// Addon version (Which will be applied to the manifest).
version = "1.0.0"

// Version of HyTale you'll build against
val hytaleVersion = "2026.02.19-1a311a592"
// You can find Hytale versions on their maven repo:
// https://maven.hytale.com/release/com/hypixel/hytale/Server/maven-metadata.xml

repositories {
    mavenCentral()
    mavenLocal()
    maven("https://jitpack.io")
    maven("https://maven.hytale.com/release")
    maven("https://maven.hytale.com/pre-release")
}

dependencies {
    compileOnly("com.github.SkriptDev:HySkript:dev~addon-loader-SNAPSHOT") // TODO change to 1.3.0 (on release)
    compileOnly("com.hypixel.hytale:Server:${hytaleVersion}")
}

tasks {
    // Not required, but this is a simple task to quickly build your addon into the HySkript addons folder.
    register("server", Copy::class) {
        dependsOn("jar")
        from("build/libs") {
            include("SampleAddon-*.jar")
            // Change this to wherever your server is located
            destinationDir = file("/Users/ShaneBee/Desktop/Server/Hytale/Creative/mods/")
        }
    }
    processResources {
        // This is used to replace the version in your addon's manifest.json file
        filesNotMatching("assets/**") {
            expand("addonVersion" to project.version, "serverVersion" to hytaleVersion)
        }
    }
}
