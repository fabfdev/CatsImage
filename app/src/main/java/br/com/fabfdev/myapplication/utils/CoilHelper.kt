package br.com.fabfdev.myapplication.utils

import android.content.Context
import coil3.ImageLoader
import coil3.gif.GifDecoder
import coil3.imageLoader

fun Context.getImageLoader(): ImageLoader {
    return imageLoader.newBuilder()
        .components {
            add(GifDecoder.Factory())
        }
        .build()
}