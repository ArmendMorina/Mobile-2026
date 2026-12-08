package com.example.ushtrimi_2.home.gallery

import androidx.lifecycle.ViewModel

//Depedency Injection : Hilt/ Dagger
class GalleryViewModel : ViewModel() {
    private val galleryRepo = GalleryRepo()

    private var images = emptyList<Int>()

    fun loadGalleryItemsByContactId(contactId: String): List<Int>{
        if (images.isEmpty()){
            images = galleryRepo.loadGalleryImages(contactId)
        }
        return images
    }
}