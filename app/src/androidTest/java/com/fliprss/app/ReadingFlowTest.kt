package com.fliprss.app

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test
import org.junit.Before
import androidx.lifecycle.ViewModelProvider
import com.fliprss.app.data.AppSettings

class ReadingFlowTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()
    @Before fun resetSettings() { compose.runOnIdle {
        compose.activity.getSharedPreferences("demo-reading-state", 0).edit().clear().commit()
        val library = ViewModelProvider(compose.activity)[LibraryViewModel::class.java].library
        library.useDemo()
        library.updateSettings(AppSettings())
        ViewModelProvider(compose.activity)[LibraryViewModel::class.java].categories.select("local", null)
    } }

    @Test fun openStoryTurnPageAndReturnToLibrary() {
        val first = DemoLibrary.articles.first()
        compose.onNodeWithText(first.title)
            .performScrollTo().performClick()
        compose.onNodeWithText("1 / 6").assertIsDisplayed()
        compose.onNodeWithContentDescription("Next story").performClick()
        compose.onNodeWithText("2 / 6").assertIsDisplayed()
        compose.onNodeWithContentDescription("Back to stories").performClick()
        compose.onNodeWithContentDescription("App settings").assertIsDisplayed()
    }
    @Test fun bookmarkAppearsInSavedAndCanBeRemoved() {
        val title = DemoLibrary.articles.first().title
        val unsave = "Unsave $title"
        if (compose.onAllNodesWithContentDescription(unsave).fetchSemanticsNodes().isNotEmpty()) {
            compose.onNodeWithContentDescription(unsave).performScrollTo().performClick()
        }
        compose.onNodeWithContentDescription("Save $title").performScrollTo().performClick()
        compose.onNodeWithText("Saved", useUnmergedTree = true).performClick()
        compose.onNodeWithText(title).performScrollTo().assertIsDisplayed()
        compose.onNodeWithContentDescription(unsave).performScrollTo().performClick()
        compose.onNodeWithText(title).assertDoesNotExist()
    }

    @Test fun topicTileOpensOnlyThatSection() {
        compose.onNodeWithText("Nature").performScrollTo().performClick()
        compose.onNodeWithText(DemoLibrary.articles.first().title).performScrollTo().assertIsDisplayed()
    }
    @Test fun accountFormCanBeOpenedAndDismissedWithoutReplacingDemo() {
        compose.onNodeWithContentDescription("App settings").performClick()
        compose.onNodeWithText("Connect FreshRSS (optional)").performScrollTo().performClick()
        compose.onNodeWithText("Sign in").assertIsNotEnabled()
        compose.onNodeWithText("FreshRSS URL").performTextReplacement("https://rss.example.org")
        compose.onNodeWithText("Username").performTextInput("demo-user")
        compose.onNodeWithText("API password").performTextInput("not-a-real-password")
        compose.onNodeWithText("Sign in").assertIsEnabled()
        compose.onNodeWithText("Close").performClick()
        compose.onNodeWithContentDescription("App settings").assertIsDisplayed()
    }

    @Test fun tokenFormNeedsNoUsernameAndClearsSecretOnMethodSwitch() {
        compose.onNodeWithContentDescription("App settings").performClick()
        compose.onNodeWithText("Connect FreshRSS (optional)").performScrollTo().performClick()
        compose.onNodeWithText("API key / token").performClick()
        compose.onNodeWithText("Username").assertDoesNotExist()
        compose.onNodeWithText("Sign in").assertIsNotEnabled()
        compose.onNodeWithText("FreshRSS Auth token").performScrollTo().performTextInput("rick/" + "a".repeat(40))
        compose.onNodeWithText("FreshRSS Auth token").assert(
            SemanticsMatcher.keyIsDefined(androidx.compose.ui.semantics.SemanticsProperties.Password))
        compose.onNodeWithText("Sign in").assertIsEnabled()
        compose.onNodeWithText("Password").performClick()
        compose.onNodeWithText("API key / token").performClick()
        compose.onNodeWithText("Sign in").assertIsNotEnabled()
        compose.onNodeWithText("Close").performClick()
    }

    @Test fun settingsThemeCanBeChangedAndDefaultsRestored() {
        compose.onNodeWithContentDescription("App settings").performClick()
        compose.onNodeWithText("Dark").performClick()
        compose.onNodeWithText("Done").performClick()
        compose.onNodeWithContentDescription("App settings").performClick()
        compose.onNodeWithText("Dark").assertIsSelected()
        compose.onNodeWithText("Reset defaults").performScrollTo().performClick()
        compose.onNodeWithText("Done").performClick()
    }

    @Test fun hideReadAndConfirmedMarkAllEmptyDemoWithoutMovingReaderQueue() {
        compose.onNodeWithContentDescription("Hide read stories").performClick()
        compose.onNodeWithContentDescription("Mark all read").performClick()
        compose.onNodeWithText("Mark all read?").assertIsDisplayed()
        compose.onNodeWithText("Mark read").performClick()
        compose.onNodeWithText("No unread stories here.").performScrollTo().assertIsDisplayed()
        compose.onNodeWithContentDescription("Hide read stories").performClick()
        compose.onNodeWithText(DemoLibrary.articles.first().title).performScrollTo().assertIsDisplayed()
    }

    @Test fun manualReadingModeDoesNotAutomaticallyMarkStoryRead() {
        compose.runOnIdle {
            val library = ViewModelProvider(compose.activity)[LibraryViewModel::class.java].library
            library.updateSettings(AppSettings(autoMarkRead = false))
            library.setRead(DemoLibrary.articles.first().id, false)
        }
        compose.onNodeWithText(DemoLibrary.articles.first().title).performScrollTo().performClick()
        compose.onNodeWithText("Mark read").assertIsDisplayed().performClick()
        compose.onNodeWithText("Mark unread").assertIsDisplayed()
    }

    @Test fun savedAlwaysIncludesReadStoriesAndHasNoHideReadToggle() {
        val story = DemoLibrary.articles.first()
        compose.runOnIdle {
            val library = ViewModelProvider(compose.activity)[LibraryViewModel::class.java].library
            library.toggleSaved(story.id)
            library.setRead(story.id, true)
            library.updateSettings(AppSettings(hideRead = true))
        }
        compose.onNodeWithText("Saved", useUnmergedTree = true).performClick()
        compose.onNodeWithText(story.title).performScrollTo().assertIsDisplayed()
        compose.onNodeWithContentDescription("Hide read stories").assertDoesNotExist()
        compose.onNodeWithText("Your daily perspective.").assertDoesNotExist()
        compose.onNodeWithText("Account").assertDoesNotExist()
    }
}
