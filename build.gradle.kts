plugins {
    kotlin("jvm") version "2.2.20"
    id("org.jetbrains.intellij.platform") version "2.20.1"
}

group = "dev.projecttitle"
version = "1.0.0"

repositories {
    mavenCentral()
    intellijPlatform {
        defaultRepositories()
    }
}

dependencies {
    intellijPlatform {
        // The IDE the plugin is compiled against and launched in by `runIde`.
        intellijIdea("2025.3")
    }
}

kotlin {
    jvmToolchain(21)
}

intellijPlatform {
    pluginConfiguration {
        ideaVersion {
            sinceBuild = "243"      // IntelliJ 2024.3 and newer
            untilBuild = provider { null } // no upper limit
        }
    }
    // The plugin only relies on a platform service, so skip the search-index step.
    buildSearchableOptions = false
}
