plugins {
    kotlin("jvm") version "2.3.0"
    id("org.jetbrains.intellij.platform") version "2.20.1"
}

group = "com.bg.ij-plugin"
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
        intellijIdea("2026.1")
    }
}

kotlin {
    jvmToolchain(25)
}

intellijPlatform {
    pluginConfiguration {
        ideaVersion {
            sinceBuild = "261"      // IntelliJ 2026.1 and newer (first release running on Java 25)
            untilBuild = provider { null } // no upper limit
        }
    }
    // The plugin only relies on a platform service, so skip the search-index step.
    buildSearchableOptions = false
}
