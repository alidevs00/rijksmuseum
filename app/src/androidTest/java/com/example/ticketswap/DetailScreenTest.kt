package com.example.ticketswap

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.ticketswap.search.domain.model.ArtObjectDetailModel
import com.example.ticketswap.search.domain.model.LabelModel
import com.example.ticketswap.search.presentation.screens.detail_screen.DetailScreenContent
import com.example.ticketswap.search.presentation.screens.detail_screen.DetailScreenState
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class DetailScreenTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testDetailScreenContent() {
        val mockState = DetailScreenState(
            artObject = ArtObjectDetailModel(
                label = LabelModel(
                    title = "Test Title",
                    makerLine = "Test Maker",
                    description = "Test Description"
                ),
                webImage = "http://test.com/image.jpg",
                objectCollection = listOf("Collection 1", "Collection 2"),
                objectNumber = "12345"
            ),
            isLoading = false
        )

        composeTestRule.setContent {
            DetailScreenContent(state = mockState, onGoBack = {})
        }

        composeTestRule.onNodeWithText("Test Title").assertIsDisplayed()

        composeTestRule.onNodeWithText("Collection 1, Collection 2").assertIsDisplayed()
    }


    @Test
    fun testLoadingState() {
        val mockState = DetailScreenState(
            artObject = ArtObjectDetailModel(
                label = LabelModel(title = "Loading Test", makerLine = "", description = ""),
                webImage = "",
                objectCollection = null,
                objectNumber = "00000"
            ),
            isLoading = true
        )

        composeTestRule.setContent {
            DetailScreenContent(state = mockState, onGoBack = {})
        }

        composeTestRule.onNodeWithTag("loadingDialog").assertIsDisplayed()
    }
}
