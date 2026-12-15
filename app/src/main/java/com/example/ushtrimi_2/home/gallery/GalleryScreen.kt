package com.example.ushtrimi_2.home.gallery

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ushtrimi_2.R
import com.example.ushtrimi_2.utlis.validateUser

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GalleryScreen(
    galleryViewModel: GalleryViewModel = viewModel(),
    contactId: String,
    onBack: () -> Unit,
    onGalleryItemClicked: (Int) -> Unit
) {

    // calling function to load data
    LaunchedEffect(contactId) {
        galleryViewModel.onAction(GalleryLoadImages(contactId))
    }

    //listen for state changes
    val state = galleryViewModel.galleryState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Images") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_back),
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->

        when {
            state.value.isLoading == true -> Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) { CircularProgressIndicator() }

            !state.value.error.isNullOrEmpty() -> Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Button(
                    onClick = {
                        galleryViewModel.onAction(GalleryRetryAction(contactId))
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                ) {
                    Text(text = state.value.error.orEmpty())
                }

            }

            else -> GalleryList(
                modifier = Modifier.padding(innerPadding),
                images = state.value.data,
                onGalleryItemClicked = onGalleryItemClicked
            )
        }

    }
}

@Composable
fun GalleryList(
    modifier: Modifier, images: List<Int>,
    onGalleryItemClicked: (Int) -> Unit
) {
    LazyVerticalGrid(
        modifier = modifier.fillMaxSize(),
        columns = GridCells.Adaptive(120.dp),
        contentPadding = PaddingValues(8.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        items(images) { image ->
            GalleryItem(
                image,
                onGalleryItemClicked
            )
        }
    }
}

@Composable
fun GalleryItem(
    imageId: Int,
    onGalleryItemClicked: (Int) -> Unit
) {
    androidx.compose.foundation.Image(
        painter = painterResource(imageId),
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .aspectRatio(1f)
            .clickable {
                onGalleryItemClicked.invoke(imageId)
            }
    )
}

/*
when {
    state.value.isLoading == true -> Box(
    modifier = Modifier.fillMaxSize().padding(innerPadding),
    contentAlignment = Alignment.Center
    ) { CircularProgressIndicator() }

    !state.value.error.isNullOrEmpty() -> Box(
    modifier = Modifier.fillMaxSize().padding(innerPadding),
    contentAlignment = Alignment.Center
    ) { Text(text = state.value.error.orEmpty()) }

    else -> GalleryList(
    modifier = Modifier.padding(innerPadding),
    images = state.value.data,
    onGalleryItemClicked = onGalleryItemClicked
    )
}*/
