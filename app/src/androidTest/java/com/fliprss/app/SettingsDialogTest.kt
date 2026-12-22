package com.fliprss.app

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.unit.Density
import androidx.test.platform.app.InstrumentationRegistry
import com.fliprss.app.data.*
import kotlinx.coroutines.*
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class SettingsDialogTest {
    @get:Rule val compose = createComposeRule()
    private val context get() = InstrumentationRegistry.getInstrumentation().targetContext
    private var oldLog: ByteArray? = null
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    private val library = LibraryController(scope, GReaderConnector(), object : SessionStore {
        override suspend fun read(): FreshRssSession? = null
        override suspend fun save(session: FreshRssSession) = Unit
        override suspend fun clear() = Unit
    }, object : DemoPreferences {
        override fun load() = DemoReadingState()
        override fun save(state: DemoReadingState) = Unit
    })
    @Before fun saveLog() { oldLog = CrashLog.file(context).takeIf { it.exists() }?.readBytes() }
    @After fun cleanup() {
        scope.cancel()
        oldLog?.let { CrashLog.file(context).writeBytes(it) } ?: CrashLog.clear(context)
    }

    private fun openSettings(fontScale: Float = 1f) {
        compose.setContent {
            val density = LocalDensity.current
            var settings by remember { mutableStateOf(AppSettings()) }
            CompositionLocalProvider(LocalDensity provides Density(density.density, fontScale)) {
                MaterialTheme {
                    SettingsDialog(LibraryState(settings = settings), library, {}, {}, onSettings = { settings = it })
                }
            }
        }
    }

    @Test fun settingsOpensWithSavedCrashAndViewClearControlsWork() {
        CrashLog.file(context).writeText("Settings crash regression fixture")
        openSettings()
        compose.onNodeWithText("Dark").performScrollTo().performClick().assertIsSelected()
        compose.onNodeWithText("List").performScrollTo().performClick().assertIsSelected()
        compose.onNodeWithText("View crash log").performScrollTo().performClick()
        compose.onNodeWithText("Settings crash regression fixture").assertIsDisplayed()
        compose.onNodeWithText("Close").performClick()
        compose.onNodeWithText("Share", substring = false).performScrollTo().assertIsDisplayed()
        compose.onNodeWithText("Clear", substring = false).performScrollTo().performClick()
        compose.onNodeWithText("No crashes have been logged.").performScrollTo().assertIsDisplayed()
    }

    @Test fun themeAndLayoutChoicesRemainAccessibleWithLargeText() {
        CrashLog.clear(context)
        openSettings(fontScale = 1.6f)
        for (theme in listOf("OLED", "System", "Light", "Dark")) {
            compose.onNodeWithText(theme).performScrollTo().performClick().assertIsSelected()
        }
        for (layout in listOf("List", "Tiles")) {
            compose.onNodeWithText(layout).performScrollTo().performClick().assertIsSelected()
        }
        compose.onNodeWithText("Done").assertIsDisplayed()
    }
}
