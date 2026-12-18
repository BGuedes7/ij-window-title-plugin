package dev.projecttitle

import com.intellij.openapi.project.Project
import com.intellij.openapi.vfs.VirtualFile
import com.intellij.openapi.wm.impl.FrameTitleBuilder

/**
 * Replaces the IDE's default window-title builder so every project window
 * is titled with just the project name: no path and no open file.
 */
class ProjectNameTitleBuilder : FrameTitleBuilder() {

    override fun getProjectTitle(project: Project): String = project.name

    // An empty file title means the open file is left out of the window title.
    override fun getFileTitle(project: Project, file: VirtualFile): String = ""
}
