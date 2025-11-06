package com.pmob.baseproj5

data class Post(
    val username: String,
    var caption: String,
    val imageResId: Int? = null,   // kalau pakai resource drawable
    var imageUri: String? = null   // kalau pakai gambar dari galeri
)
