package com.example.questnavigastugas_091

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.questnavigastugas_091.ui.theme.QuestNavigasTugas_091Theme
import com.example.questnavigastugas_091.view.DataApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuestNavigasTugas_091Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    (
                        DataApp( modifier = Modifier.padding(innerPadding))
                    )
                }
            }
        }
    }
}

