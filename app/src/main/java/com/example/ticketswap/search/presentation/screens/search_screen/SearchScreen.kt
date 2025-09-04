package com.example.ticketswap.search.presentation.screens.search_screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.ticketswap.R
import com.example.ticketswap.search.domain.model.ArtObjectModel
import com.example.ticketswap.search.presentation.ui.CustomButton
import com.example.ticketswap.search.presentation.ui.LoadingDialog
import com.example.ticketswap.search.presentation.util.Constant

@Composable
internal fun SearchScreen(
    navController: NavController
) {
    val viewModel: SearchScreenViewModel = hiltViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(state.artObjects) {
        viewModel.getArtObjects()
    }

    SearchScreenContent(
        state = state,
        onNavigateToDetail = { objectNumber ->
            navController.navigate("detail_screen/$objectNumber")
        },
        onRetry = { viewModel.getArtObjects() }
    )
}

@Composable
internal fun SearchScreenContent(
    state: SearchScreenState,
    onNavigateToDetail: (String) -> Unit,
    onRetry: () -> Unit
) {
    var query by remember { mutableStateOf(Constant.EMPTY_STRING) }

    val filteredArtObjects by remember(query, state.artObjects) {
        derivedStateOf {
            state.artObjects.filter { it.title.contains(query, ignoreCase = true) }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.BottomCenter
    ) {
        BackgroundImage()
        SurfaceOverlay()

        Column(
            verticalArrangement = Arrangement.Top,
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            LoadingDialog(isLoading = state.isLoading)

            SearchBarSection(query = query, onQueryChange = { query = it })

            if (!state.isLoading) {
                when {
                    filteredArtObjects.isEmpty() && query.isNotEmpty() -> EmptyResultMessage()
                    filteredArtObjects.isNotEmpty() -> ArtObjectList(
                        artObjects = filteredArtObjects,
                        onNavigateToDetail = onNavigateToDetail
                    )
                }
            }
        }

        RetryButton(onRetry = onRetry)
    }
}

@Composable
private fun BackgroundImage() {
    Image(
        painter = painterResource(id = R.drawable.milkmaid),
        contentDescription = "Milk maid",
        modifier = Modifier.fillMaxSize(),
        contentScale = ContentScale.Crop
    )
}

@Composable
private fun SurfaceOverlay() {
    Surface(
        color = Color.White.copy(alpha = 0.5f),
        modifier = Modifier.fillMaxSize()
    ) {}
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SearchBarSection(query: String, onQueryChange: (String) -> Unit) {
    SearchBar(
        query = query,
        onQueryChange = onQueryChange,
        onSearch = {},
        active = false,
        onActiveChange = {},
        placeholder = { Text("Search for an art object...") },
        content = {},
        modifier = Modifier.testTag("searchBar")
    )
}

@Composable
private fun RetryButton(onRetry: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        contentAlignment = Alignment.BottomCenter
    ) {
        CustomButton(onClick = onRetry, text = "Refresh")
    }
}

@Composable
private fun EmptyResultMessage() {
    Box(
        contentAlignment = Alignment.TopCenter,
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 8.dp)
    ) {
        Text(
            text = "We couldn't find any art objects...",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
private fun ArtObjectList(
    artObjects: List<ArtObjectModel>,
    onNavigateToDetail: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.padding(bottom = 48.dp)
    ) {
        items(artObjects) { item ->
            ArtObjectItem(item = item, onNavigateToDetail = onNavigateToDetail)
        }
    }
}

@Composable
private fun ArtObjectItem(item: ArtObjectModel, onNavigateToDetail: (String) -> Unit) {
    Text(
        text = item.title,
        fontWeight = FontWeight.Bold,
        modifier = Modifier
            .padding(8.dp)
            .clickable { onNavigateToDetail(item.objectNumber) }
    )
}



