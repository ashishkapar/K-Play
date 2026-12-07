package com.example.kplay

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.compose.KPlayTheme
import com.example.kplay.model.Song
import com.example.kplay.model.SongRepo.songs

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KPlayTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainKPlayInterface(Modifier)
                }
            }
        }
    }
}

@Composable
fun MainKPlayInterface(modifier:Modifier = Modifier){
    val doesExistsFolder: Boolean = folderCreateKPlay()
    fileExtract()

    val fileList = songs

    Scaffold(
    ) {
        innerPadding->
        LazyColumn(modifier.padding(innerPadding)) {
            items(listOfSong){file->
                FileCard(file)
            }
        }
    }

}

@Composable
fun FileCard(file: Song, modifier:Modifier = Modifier){
    Card() {
        Text(
            text = "${file}."
        )
    }
}