package com.example.ticketswap.search.presentation.screens.detail_screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.ticketswap.search.domain.model.ArtObjectDetailModel
import com.example.ticketswap.search.presentation.ui.CustomButton
import com.example.ticketswap.search.presentation.ui.CustomText
import com.example.ticketswap.search.presentation.ui.ImageWithPlaceholder
import com.example.ticketswap.search.presentation.ui.LoadingDialog
import java.util.Locale

@Composable
internal fun DetailScreen(
    navController: NavController,
    objectNumber: String?
) {
    val viewModel: DetailScreenViewModel = hiltViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(objectNumber) {
        viewModel.getArtObjectDetails(objectNumber)
    }

    DetailScreenContent(
        state = state,
        onGoBack = { navController.popBackStack() }
    )
}

@Composable
fun DetailScreenContent(
    state: DetailScreenState,
    onGoBack: () -> Unit
) {
    val artObject = state.artObject
    val backgroundColor = getAdjustedBackgroundColor(artObject.color)

    BackgroundColumn(
        modifier = Modifier
            .background(backgroundColor)
            .padding(16.dp)
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        LoadingDialog(isLoading = state.isLoading)

        ImageWithPlaceholder(
            imageUrl = artObject.webImage,
            contentDescription = artObject.label.title
        )

        Spacer(modifier = Modifier.height(16.dp))

        ArtObjectInfo(artObject)

        CustomButton(
            text = "Return",
            onClick = onGoBack
        )
    }
}

@Composable
private fun BackgroundColumn(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top,
        content = content
    )
}

@Composable
private fun ArtObjectInfo(artObject: ArtObjectDetailModel) {
    CustomText(
        text = artObject.label.title,
        fallbackText = "Untitled",
        isTitle = true
    )
    CustomText(
        text = artObject.label.makerLine
    )
    CustomText(
        text = artObject.label.description,
        fallbackText = "No description available"
    )
    CollectionText(artObject.objectCollection)
    CustomText(
        text = artObject.objectNumber
    )
}

@Composable
private fun CollectionText(collection: List<String>?) {
    val formattedCollection = if (collection.isNullOrEmpty()) {
        "No collection available"
    } else {
        formatCollection(collection)
    }

    Text(
        text = formattedCollection,
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(bottom = 8.dp)
    )
}

private fun getAdjustedBackgroundColor(
    colorHex: String?,
    fallbackColor: Color = Color(0xFFC2BFA4)
): Color {
    return colorHex?.let {
        try {
            val color = Color(android.graphics.Color.parseColor(it))
            if (getColorBrightness(color) < 128f) fallbackColor else color
        } catch (e: IllegalArgumentException) {
            fallbackColor
        }
    } ?: fallbackColor
}

private fun getColorBrightness(color: Color): Float {
    val r = color.red * 255
    val g = color.green * 255
    val b = color.blue * 255
    return 0.2126f * r + 0.7152f * g + 0.0722f * b
}

private fun formatCollection(collection: List<String>?): String {
    return collection?.joinToString(", ") { word ->
        word.replaceFirstChar { it.titlecase(Locale.ROOT) }
    } ?: "Not available"
}



