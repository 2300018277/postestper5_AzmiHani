package com.hani.postestper5_Hani

import android.net.Uri

data class Feed(
    val profileImageResId: Int,   // foto profil user
    val username: String,
    val imageResId: Int? = null,          // foto post yang diupload
    val caption: String,
    //val imageResId2 : Int,
    //val caption2 : String
    val imageUri: Uri? = null
)
