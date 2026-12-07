package com.example.kplay

import android.os.Environment
import java.io.File


fun folderCreateKPlay(): Boolean{
    val kPlay = File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC),
        "K-Play"
    )
    if (!kPlay.exists()){
        kPlay.mkdirs()
        return true
    }
    return false
}
