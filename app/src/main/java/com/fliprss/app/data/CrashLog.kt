package com.fliprss.app.data

import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.content.FileProvider
import java.io.File
import java.io.PrintWriter
import java.io.StringWriter
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Records uncaught exceptions (crashes) to an on-device log so they can be reviewed
 * or shared for debugging. Installed once from the Application; the previous default
 * handler is chained so the app still crashes normally afterwards.
 */
object CrashLog {
    const val MAX_BYTES = 256 * 1024

    fun file(context: Context): File = File(File(context.filesDir, "debug").apply { mkdirs() }, "crash-log.txt")

    fun install(context: Context) {
        val app = context.applicationContext
        val previous = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { thread, error ->
            runCatching {
                val f = file(app)
                f.appendText(report(appVersion(app), device(), thread.name, error, now()))
                trimTo(f, MAX_BYTES)
            }
            previous?.uncaughtException(thread, error)
        }
    }

    /** Pure, testable report formatter. */
    fun report(appVersion: String, device: String, thread: String, error: Throwable, stamp: String): String = buildString {
        append("===== CRASH $stamp =====\n")
        append("App: FlipRSS $appVersion\n")
        append("Device: $device\n")
        append("Thread: $thread\n")
        val trace = StringWriter().also { error.printStackTrace(PrintWriter(it)) }.toString()
        append(trace)
        append("\n\n")
    }

    /** Keep only the newest [maxBytes] of the log so it can't grow without bound. */
    fun trimTo(file: File, maxBytes: Int) {
        if (!file.exists() || file.length() <= maxBytes) return
        val bytes = file.readBytes()
        file.writeBytes(bytes.copyOfRange(bytes.size - maxBytes, bytes.size))
    }

    fun read(context: Context): String = file(context).let { if (it.exists()) it.readText() else "" }

    fun clear(context: Context) { file(context).delete() }

    fun share(context: Context) {
        val f = file(context)
        if (!f.exists()) return
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.updates", f)
        val send = Intent(Intent.ACTION_SEND).setType("text/plain")
            .putExtra(Intent.EXTRA_STREAM, uri).addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        context.startActivity(Intent.createChooser(send, "Share crash log"))
    }

    private fun now() = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(Date())

    private fun appVersion(context: Context) = runCatching {
        val p = context.packageManager.getPackageInfo(context.packageName, 0)
        @Suppress("DEPRECATION") "${p.versionName} (${p.versionCode})"
    }.getOrDefault("unknown")

    private fun device() =
        "${Build.MANUFACTURER} ${Build.MODEL}, Android ${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT})"
}
