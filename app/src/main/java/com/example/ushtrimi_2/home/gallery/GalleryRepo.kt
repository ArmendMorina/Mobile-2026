package com.example.ushtrimi_2.home.gallery

import android.util.Log
import com.example.ushtrimi_2.R
import kotlinx.coroutines.delay
import kotlin.random.Random

class GalleryRepo(
) {

    private val  TAG = "GalleryRepo"

    suspend fun loadGalleryImages(contactId:String ): List<Int>{
        val successfullyLoadedImages= Random.nextBoolean()

        Log.d(TAG,"Loading images for contact with contactId: ${contactId}")
        delay(5000)

        if (!successfullyLoadedImages){
            throw Exception("Error thrown while getting data......")
        }


        Log.d(TAG,"Images are loded successfully from API ")

        return listOf(
            R.drawable.img_1,R.drawable.img_2,R.drawable.img_3,
            R.drawable.img_4,R.drawable.img_5,R.drawable.img_6, R.drawable.img_16,
            R.drawable.img_7, R.drawable.img_8, R.drawable.img_9, R.drawable.img_11,
            R.drawable.img_10,
            R.drawable.img_1,R.drawable.img_2,R.drawable.img_3,
            R.drawable.img_4,R.drawable.img_5,R.drawable.img_6, R.drawable.img_16,
            R.drawable.img_7, R.drawable.img_8, R.drawable.img_9, R.drawable.img_11,
            R.drawable.img_10,
            R.drawable.img_1,R.drawable.img_2,R.drawable.img_3,
            R.drawable.img_4,R.drawable.img_5,R.drawable.img_6, R.drawable.img_16,
            R.drawable.img_7, R.drawable.img_8, R.drawable.img_9, R.drawable.img_11,
            R.drawable.img_10
        )
    }
}
