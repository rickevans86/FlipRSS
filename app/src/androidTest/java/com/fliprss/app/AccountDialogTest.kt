package com.fliprss.app

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.StateRestorationTester
import androidx.compose.ui.test.junit4.createComposeRule
import com.fliprss.app.data.*
import kotlinx.coroutines.*
import org.junit.After
import org.junit.Rule
import org.junit.Test

/** Exercises the account form directly, independently of Settings' existing runtime crash (#65). */
class AccountDialogTest {
    @get:Rule val compose = createComposeRule()
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    private val library = LibraryController(scope, GReaderConnector(), object : SessionStore {
        override suspend fun read(): FreshRssSession? = null
        override suspend fun save(session: FreshRssSession) = Unit
        override suspend fun clear() = Unit
    }, object : DemoPreferences {
        override fun load() = DemoReadingState()
        override fun save(state: DemoReadingState) = Unit
    })
    @After fun close() { scope.cancel() }

    @Test fun tokenFormNeedsNoUsernameAndClearsSecretsOnSwitchAndForget() {
        compose.setContent { MaterialTheme { AccountDialog(LibraryState(), library) {} } }
        compose.onNodeWithText("API key / token").performClick()
        compose.onNodeWithText("Username").assertDoesNotExist()
        compose.onNodeWithText("Sign in").assertIsNotEnabled()
        compose.onNodeWithText("FreshRSS Auth token").performScrollTo().performTextInput("rick/" + "a".repeat(40))
        compose.onNodeWithText("FreshRSS Auth token").assert(SemanticsMatcher.keyIsDefined(SemanticsProperties.Password))
        compose.onNodeWithText("Sign in").assertIsEnabled()
        compose.onNodeWithText("Password").performScrollTo().performClick()
        compose.onNodeWithText("API key / token").performClick()
        compose.onNodeWithText("Sign in").assertIsNotEnabled()
        compose.onNodeWithText("FreshRSS Auth token").performScrollTo().performTextInput("rick/" + "a".repeat(40))
        compose.onNodeWithText("Forget saved sign-in").performScrollTo().performClick()
        compose.onNodeWithText("Sign in").assertIsNotEnabled()
    }

    @Test fun tokenDoesNotSurviveSavedInstanceRestoration() {
        val restoration = StateRestorationTester(compose)
        restoration.setContent { MaterialTheme { AccountDialog(LibraryState(), library) {} } }
        compose.onNodeWithText("API key / token").performClick()
        compose.onNodeWithText("FreshRSS Auth token").performScrollTo().performTextInput("rick/" + "a".repeat(40))
        compose.onNodeWithText("Sign in").assertIsEnabled()
        restoration.emulateSavedInstanceStateRestore()
        compose.onNodeWithText("FreshRSS Auth token").assertExists()
        compose.onNodeWithText("Sign in").assertIsNotEnabled()
    }
}
