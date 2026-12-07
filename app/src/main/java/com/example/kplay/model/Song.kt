package com.example.kplay.model

import com.example.kplay.listOfSong
data class Song(
    val songName: String
)

object SongRepo{
    val songs = listOfSong
}