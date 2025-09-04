package com.example.ticketswap

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.ticketswap.search.domain.model.ArtObjectModel
import com.example.ticketswap.search.presentation.screens.search_screen.SearchScreenContent
import com.example.ticketswap.search.presentation.screens.search_screen.SearchScreenState
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class SearchScreenContentTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testLoadingState() {
        val mockState = SearchScreenState(
            artObjects = emptyList(),
            isLoading = true
        )

        composeTestRule.setContent {
            SearchScreenContent(
                state = mockState,
                onNavigateToDetail = {},
                onRetry = {}
            )
        }

        composeTestRule.onNodeWithTag("loadingDialog").assertIsDisplayed()
    }

    @Test
    fun testArtObjectListState() {
        val mockArtObjects = listOf(
            ArtObjectModel(title = "Art 1", objectNumber = "1"),
            ArtObjectModel(title = "Art 2", objectNumber = "2")
        )
        val mockState = SearchScreenState(
            artObjects = mockArtObjects,
            isLoading = false
        )

        composeTestRule.setContent {
            SearchScreenContent(
                state = mockState,
                onNavigateToDetail = { },
                onRetry = { }
            )
        }

        composeTestRule.onNodeWithText("Art 1").assertIsDisplayed()
        composeTestRule.onNodeWithText("Art 2").assertIsDisplayed()
    }

    @Test
    fun testArtObjectClickNavigation() {
        val mockArtObject = ArtObjectModel(title = "Art 1", objectNumber = "1")
        val mockState = SearchScreenState(
            artObjects = listOf(mockArtObject),
            isLoading = false
        )

        composeTestRule.setContent {
            SearchScreenContent(
                state = mockState,
                onNavigateToDetail = { },
                onRetry = { }
            )
        }

        composeTestRule.onNodeWithText("Art 1").performClick()
    }

    @Test
    fun testRetryButton() {
        val mockState = SearchScreenState(
            artObjects = emptyList(),
            isLoading = false
        )

        composeTestRule.setContent {
            SearchScreenContent(
                state = mockState,
                onNavigateToDetail = { },
                onRetry = { }
            )
        }

        composeTestRule.onNodeWithText("Refresh").assertIsDisplayed()

        composeTestRule.onNodeWithText("Refresh").performClick()
    }
}


