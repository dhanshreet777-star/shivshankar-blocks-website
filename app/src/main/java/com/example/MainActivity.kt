package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.ui.ShivshankarAppScreen
import com.example.ui.theme.ShivshankarTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge(
      statusBarStyle = SystemBarStyle.dark(android.graphics.Color.parseColor("#1A1C1E")),
    )
    setContent {
      ShivshankarTheme {
        ShivshankarAppScreen()
      }
    }
  }
}

@Preview(showBackground = true)
@Composable
fun ShivshankarAppPreview() {
  ShivshankarTheme {
    ShivshankarAppScreen()
  }
}
