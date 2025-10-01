package com.example.tweetsDemo.main.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowCompat
import com.example.tweetsDemo.core.ui.components.HeaderBar
import com.example.tweetsDemo.core.ui.components.TextView
import com.example.tweetsDemo.core.ui.components.TextViewClick
import com.example.tweetsDemo.ui.theme.AppTheme
import com.example.tweetsDemo.ui.theme.MainTheme
import com.example.tweetsDemo.welcome.presentation.OnBoardingScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen()
        enableEdgeToEdge()
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContent {
            MainTheme {
                Box(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
                    OnBoardingScreen()
                }
                //ExampleScreen()
                /*Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier.padding(innerPadding),
                        verticalArrangement = Arrangement.Top
                    ) {
                        HeaderBar("Header", "body", modifier = Modifier)
                        Greeting(
                            name = "Android"
                        )
                        TypographyDemoScreen()
                    }
                }*/
            }
        }
    }
}

@Composable
fun TypographyDemoScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "Display Large",
            style = MaterialTheme.typography.displayLarge,
            modifier = Modifier.background(
                MaterialTheme.colorScheme.tertiary
            )
        )
        Text("Display Medium", style = MaterialTheme.typography.displayMedium)
        Text("Display Small", style = MaterialTheme.typography.displaySmall)
        Text("Headline Large", style = MaterialTheme.typography.headlineLarge)
        Text("Headline Medium", style = MaterialTheme.typography.headlineMedium)
        Text("Body Large", style = MaterialTheme.typography.bodyLarge)
        Text("Body Medium", style = MaterialTheme.typography.bodyMedium)
        Text("Label Small", style = MaterialTheme.typography.labelSmall)
        Text("Label Large", style = MaterialTheme.typography.labelLarge)
    }
}
@Composable
fun ExampleScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background) // ✅ custom
            .padding(16.dp)
    ) {

        HeaderBar(title = "Title", subtitle = "Subtitle")

        TextView("Hello World", color = AppTheme.colors.textColor)
        TextViewClick("Hello World click ", color = AppTheme.colors.textColor, onClick = {
            println("Text clicked!")
        })
        Button(
            onClick = {},
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary, // ✅ default
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Text("Click Me")
        }
    }
}


@PreviewLightDark
@Preview(showBackground = true, showSystemUi = true)
@PreviewScreenSizes
@Composable
fun GreetingPreview() {
    MainTheme {
        ExampleScreen()
        /*Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            ExampleScreen(Modifier.padding(innerPadding)))
        }*/
    }
}