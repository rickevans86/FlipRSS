package com.fliprss.app

import android.app.Application
import com.fliprss.app.data.CrashLog

class FlipRssApp : Application() {
    override fun onCreate() {
        super.onCreate()
        CrashLog.install(this)
    }
}
