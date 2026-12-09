package com.example.kplay

import android.os.Environment
import android.util.Log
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


fun folderGetFileNames():List<File>{
    val musicDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC)
    val kPlayDir = File(musicDir,"K-Play")

    Log.d("kPlayFileExists","path=${kPlayDir.absolutePath} exists=${kPlayDir.exists()}")
    val files = kPlayDir.listFiles()
    Log.d("kPlayListSize","listFiles = ${files?.size}")
    val audioExtension = setOf("mp3","m4a","wav","flac","ogg","aac")
    return files?.filter{it.isFile&&it.extension.lowercase() in audioExtension}?:emptyList()
}

