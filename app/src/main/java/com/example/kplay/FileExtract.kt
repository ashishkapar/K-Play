package com.example.kplay

import android.os.Environment
import android.util.Log
import com.example.kplay.model.Song
import java.io.File


val listOfSong: MutableList<Song> = mutableListOf()


fun fileExtract(){

    val folder = File(
        Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC),
        "K-Play"
    )
    folder.listFiles()?.forEach{ file ->
        listOfSong.add(Song("${file.name}"))
    }
}