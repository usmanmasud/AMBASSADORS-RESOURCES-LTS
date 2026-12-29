package ng.com.ambassadorsresourcesltd

import android.content.Intent
import android.graphics.Bitmap
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import java.io.File

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [36], qualifiers = "w360dp-h640dp-xxhdpi")
class AppTest {
    @get:Rule
    val rule = createAndroidComposeRule<MainActivity>()

    private fun sent(): Intent? = shadowOf(rule.activity.application).nextStartedActivity

    // Pictures are saved to app/build/screenshots.
    private fun picture(name: String) {
        val file = File("build/screenshots/$name.png").apply { parentFile!!.mkdirs() }
        val image = rule.onRoot().captureToImage().asAndroidBitmap()
        file.outputStream().use { image.compress(Bitmap.CompressFormat.PNG, 100, it) }
    }

    private fun fillForm() {
        rule.onNodeWithText("Your name or business").performScrollTo().performTextInput("Ada & Sons")
        rule.onNodeWithText("City and state").performScrollTo().performTextInput("Kano")
        rule.onNodeWithText("Area of work").performScrollTo().performClick()
        rule.onNodeWithText("Technology and digital").performClick()
        rule.onNodeWithText("What do you do, and for how long?").performScrollTo().performTextInput("Websites & online shops, 5 years")
    }

    @Test
    fun completedFormOpensEmail() {
        picture("home")
        rule.onNodeWithText("You agree and start").performScrollTo()
        picture("home-lower")
        rule.onAllNodesWithText("I offer skills").onFirst().performScrollTo().performClick()
        rule.onNodeWithText("I offer skills").assertIsSelected()
        fillForm()
        picture("form")
        rule.onNodeWithText("Continue by email").performScrollTo().performClick()

        val intent = sent()!!
        assertEquals(Intent.ACTION_SENDTO, intent.action)
        assertEquals(
            "mailto:$EMAIL?subject=App enquiry&body=" + listOf(
                "Hello Ambassadors Resources Ltd.", "I offer skills or services.", "",
                "Name: Ada & Sons", "Location: Kano", "Area: Technology and digital", "", "Websites & online shops, 5 years",
            ).joinToString("\r\n"),
            android.net.Uri.decode(intent.dataString),
        )
    }

    @Test
    fun emptyFormIsNotSent() {
        rule.onAllNodesWithText("I need someone").onFirst().performScrollTo().performClick()
        rule.onNodeWithText("Continue by email").performScrollTo().performClick()
        assertNull(sent())
        rule.onNodeWithText("Please fill in the fields marked in red.").performScrollTo().assertIsDisplayed()
        picture("errors")
    }

    @Test
    fun phoneWithoutEmailAppShowsTheAddress() {
        shadowOf(rule.activity.application).checkActivities(true)
        rule.onAllNodesWithText("I offer skills").onFirst().performScrollTo().performClick()
        fillForm()
        rule.onNodeWithText("Continue by email").performScrollTo().performClick()
        rule.onNodeWithText("No email app was found on this phone. Please write to $EMAIL.").assertExists()
    }

    @Test
    fun privacyLinkOpensThePolicy() {
        rule.onNodeWithText("Privacy policy").performScrollTo().performClick()
        rule.waitForIdle()
        assertEquals(PRIVACY_URL, sent()!!.dataString)
    }

    @Test
    fun backReturnsHome() {
        rule.onAllNodesWithText("I need someone").onFirst().performScrollTo().performClick()
        rule.onNodeWithText("Continue by email").assertExists() // waits for the form to open
        rule.runOnUiThread { rule.activity.onBackPressedDispatcher.onBackPressed() }
        rule.onNodeWithText("What we help with").assertExists()
        assertFalse(rule.activity.isFinishing)
    }
}
