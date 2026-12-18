# Project Name Title

An IntelliJ plugin that sets every project window's title to just the project name.

## Build

You need JDK 17 or newer. Gradle downloads JDK 25 and IntelliJ itself on the first run.

    ./gradlew buildPlugin          # Windows: gradlew.bat buildPlugin

The plugin is written to `build/distributions/project-name-title-1.0.0.zip`.

To try it in a sandboxed IDE before installing it:

    ./gradlew runIde

## Install

In IntelliJ, open Settings → Plugins, click the gear icon → **Install Plugin from Disk…**,
pick the zip, then restart the IDE.

## Change the title

In `src/main/kotlin/dev/projecttitle/ProjectNameTitle.kt`, change every `project.name`
(there are two) to the title you want, for example `"${project.name} – IntelliJ"`.
