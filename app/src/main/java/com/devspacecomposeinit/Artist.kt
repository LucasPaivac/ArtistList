package com.devspacecomposeinit

import android.graphics.Bitmap
import androidx.annotation.DrawableRes

data class Artist(
    val name: String,
    val lastSeenOline: String,
    @DrawableRes val image: Int,
    @DrawableRes val art: Int
) {

}
