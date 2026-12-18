package dev.projecttitle

import com.intellij.openapi.application.EDT
import com.intellij.openapi.components.service
import com.intellij.openapi.project.Project
import com.intellij.openapi.startup.ProjectActivity
import com.intellij.openapi.wm.WindowManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/** Runs when a project opens and locks its window title to the project name. */
class ProjectNameTitleActivity : ProjectActivity {
    override suspend fun execute(project: Project) {
        withContext(Dispatchers.EDT) {
            val frame = WindowManager.getInstance().getFrame(project) ?: return@withContext
            project.service<ProjectTitleLock>().lock(frame)
        }
    }
}