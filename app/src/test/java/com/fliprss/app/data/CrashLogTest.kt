package com.fliprss.app.data

import java.io.File
import org.junit.Assert.*
import org.junit.Test

class CrashLogTest {
    @Test fun reportContainsContextAndStackTrace() {
        val r = CrashLog.report("0.14.0 (18)", "Pixel 8, Android 14 (34)", "main",
            IllegalStateException("boom"), "2026-12-01 09:00:00")
        assertTrue(r.contains("===== CRASH 2026-12-01 09:00:00 ====="))
        assertTrue(r.contains("App: FlipRSS 0.14.0 (18)"))
        assertTrue(r.contains("Device: Pixel 8, Android 14 (34)"))
        assertTrue(r.contains("Thread: main"))
        assertTrue(r.contains("java.lang.IllegalStateException: boom"))
        assertTrue(r.contains("at com.fliprss.app.data.CrashLogTest"))
    }

    @Test fun trimKeepsNewestBytesOnly() {
        val f = File.createTempFile("crash", ".txt")
        f.writeText("A".repeat(100) + "B".repeat(50))
        CrashLog.trimTo(f, 50)
        assertEquals(50, f.length().toInt())
        assertEquals("B".repeat(50), f.readText())
        f.delete()
    }

    @Test fun trimLeavesSmallLogUntouched() {
        val f = File.createTempFile("crash", ".txt")
        f.writeText("short")
        CrashLog.trimTo(f, 50)
        assertEquals("short", f.readText())
        f.delete()
    }
}
