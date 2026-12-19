package cam.optic

import android.app.Application
import java.io.File

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        val previous = Thread.getDefaultUncaughtExceptionHandler()
        val file = File(filesDir, "last_crash.txt")
        Thread.setDefaultUncaughtExceptionHandler { thread, error ->
            try {
                file.writeText(
                    "Thread: ${thread.name}\n" + android.util.Log.getStackTraceString(error)
                )
            } catch (_: Throwable) {}
            previous?.uncaughtException(thread, error)
        }
    }
}
