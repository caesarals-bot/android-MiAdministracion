package com.ideasprojects.cesar_londono_20250803

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ideasprojects.cesar_londono_20250803.ui.theme.Cesar_londono_20250803Theme
import com.ideasprojects.cesar_londono_20250803.ui.theme.screens.Navigation

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Cesar_londono_20250803Theme {
                Navigation()
            }
        }
    }
}

