package com.example.ushtrimi_2.home.gallery

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

//Depedency Injection : Hilt/ Dagger
class GalleryViewModel : ViewModel() {
    private val galleryRepo = GalleryRepo()

    val galleryState = MutableStateFlow<GalleryUiState>(GalleryUiState())

    private var images = emptyList<Int>()

    private fun loadGalleryItemsByContactId(contactId: String) {
        viewModelScope.launch {
            if (images.isEmpty()) {
                val oldState = galleryState.value
                val newState = oldState.copy(
                    isLoading = true
                )
                galleryState.value = newState
                try {
                    images = galleryRepo.loadGalleryImages(contactId)
                    val oldState = galleryState.value
                    val newState = oldState.copy(
                        isLoading = false,
                        data = images,
                        error = ""
                    )
                    galleryState.value = newState
                } catch (e: Exception) {
                    val newState = GalleryUiState(
                        isLoading = false,
                        data = emptyList(),
                        error = e.localizedMessage
                            ?: "Soemthing went wrong while getting data from backend......"
                    )
                    galleryState.value = newState
                }
            }

        }
    }

    fun onAction(action: GalleryUiAction) {

        when(action){
            is  GalleryRetryAction ->{
                loadGalleryItemsByContactId(action.contactId)
            }

            is GalleryLoadImages ->{
                val contctId = action.contactId
                loadGalleryItemsByContactId(contctId)
            }

            is GalleryLikeAction ->{

            }
        }
    }

}

data class GalleryUiState(
    val isLoading: Boolean? = null,
    val data: List<Int> = emptyList(),
    val error: String? = null
)

class GalleryRetryAction(val contactId: String) : GalleryUiAction
class GalleryShareAction() : GalleryUiAction
class GalleryLikeAction() : GalleryUiAction
class GalleryLoadImages(val contactId: String) : GalleryUiAction

interface GalleryUiAction
