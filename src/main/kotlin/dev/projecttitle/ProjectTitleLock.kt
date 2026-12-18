package dev.projecttitle

import com.intellij.openapi.Disposable
import com.intellij.openapi.components.Service
import com.intellij.openapi.project.Project
import java.beans.PropertyChangeListener
import javax.swing.JFrame


/**
 * Keeps the window title equal to the project name. IntelliJ rewrites the title
 * whenever you switch files, so this listens for every title change and puts the
 * project name back. That name is also what the Windows taskbar, Alt+Tab and the
 * macOS Dock show.
 */
@Service(Service.Level.PROJECT)
class ProjectTitleLock(private val project: Project) : Disposable {

    private var frame: JFrame? = null

    private val listener = PropertyChangeListener {
        val f = frame ?: return@PropertyChangeListener
        val wanted = project.name
        if (f.title != wanted) f.title = wanted
    }

    fun lock(frame: JFrame) {
        if (this.frame === frame) return
        dispose()
        this.frame = frame
        frame.addPropertyChangeListener("title", listener)
        frame.title = project.name
    }

    override fun dispose() {
        frame?.removePropertyChangeListener("title", listener)
        frame = null
    }
}
