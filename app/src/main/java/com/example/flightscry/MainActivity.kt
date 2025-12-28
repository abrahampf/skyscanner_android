package com.example.flightscry

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
//package com.example.flightscry
//
//import android.os.Bundle
//import androidx.activity.ComponentActivity
//import androidx.activity.compose.setContent
//import androidx.activity.enableEdgeToEdge
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.padding
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.viewinterop.AndroidView
//import com.example.flightscry.ui.theme.FlightscryTheme
//
//import net.skyscanner.backpack.card.BpkCardView
//import net.skyscanner.backpack.text.BpkText
//
//class MainActivity : ComponentActivity() {
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContentView(R.layout.activity_main)
//        setContent {
//            FlightscryTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    BpkCardWithText()
//                }
//            }
//        }
//    }
//}
//
//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Text(
//        text = "Hello $name!",
//        modifier = modifier
//    )
//}
//
//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    FlightscryTheme {
//        Greeting("GREETING PREVIEW")
//    }
//}
//
//@Composable
//fun BpkCardWithText(modifier: Modifier = Modifier) {
//    AndroidView(
//        factory = { context ->
//            val cardView = BpkCardView(context).apply {
//                padded = true
//                elevationLevel = BpkCardView.ElevationLevel.FOCUSED
//                cornerStyle = BpkCardView.CornerStyle.LARGE
//            }
//            val textView = BpkText(context).apply {
//                text = "Departure"
//                textStyle = BpkText.TextStyle.Heading1
//            }
//            cardView.addView(textView)
//            cardView
//        },
//        modifier = modifier
//    )
//}