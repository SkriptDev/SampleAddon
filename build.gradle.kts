plugins {
    id("java")
}

// Group name for your project
group = "com.github.skriptdev"
// Addon version (Which will be applied to the manifest).
version = "1.0.0"

// Version of HyTale you'll build against
val hytaleVersion = "2026.01.29-301e13929"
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
    compileOnly("com.github.SkriptDev:HySkript:1.0.0-addon-test") // TODO change before release
    compileOnly("com.hypixel.hytale:Server:${hytaleVersion}")
}

tasks {
    register("server", Copy::class) {
        dependsOn("jar")
        from("build/libs") {
            include("SampleAddon-*.jar")
            destinationDir = file("/Users/ShaneBee/Desktop/Server/Hytale/Creative/mods/skript_HySkript/addons")
        }
    }
    processResources {
        filesNotMatching("assets/**") {
            expand("addonVersion" to project.version)
        }
    }
}
