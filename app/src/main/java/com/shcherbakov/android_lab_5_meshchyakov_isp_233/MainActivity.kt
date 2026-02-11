//package com.meshcheryakov_lab_5_meshcheryakov
package com.shcherbakov.android_lab_5_meshchyakov_isp_233

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedIntstanceState: Bundle?) {
        super.onCreate(savedIntstanceState)
        enableEdgeToEdge()
        setContent {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text(text = "Scaffold example") }
                    )
                },
                floatingActionButton = {
                    FloatingActionButton(onClick = { }) {
                        Text(text = "+")
                    }
                }
            ) {paddingValues ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                     Text(text = "Основное содержимое экрана")
                }
            }


        }
    }
}
//setContent {
//    val symbols = "Hello world!".filter { it.isLetter() }
//    Column( modifier = Modifier
//        .fillMaxSize()
//        .padding(8.dp)
//        .background(color = Color.Green),
//        verticalArrangement = Arrangement.SpaceEvenly,
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        Row(
//            modifier = Modifier.fillMaxWidth(),
//            horizontalArrangement = Arrangement.SpaceEvenly
//        ) {
//            for(char in symbols.reversed()) {
//                Text(
//
//                    text = char.toString(),
//                    fontWeight = FontWeight.ExtraBold,
//                    color = Color.Blue,
//                    fontSize = 20.sp,
//                    letterSpacing = 24.sp
//                )
//            }
//            Spacer(modifier = Modifier.height(16.dp))
//            Row(
//                modifier = Modifier.fillMaxWidth(),
//                horizontalArrangement = Arrangement.SpaceEvenly
//            ) {
//                for(char in symbols) {
//                    Text(
//
//                        text = char.toString(),
//                        fontWeight = FontWeight.ExtraBold,
//                        color = Color.Red,
//                        fontSize = 20.sp,
//                        letterSpacing = 24.sp
//                    )
//                }
//            }
//        }
//
//
//    }
//}
//Column(
//modifier = Modifier
//.fillMaxSize()
//.background(Color.White)
//.padding(16.dp),
//verticalArrangement =   Arrangement.SpaceEvenly,
//horizontalAlignment = Alignment.CenterHorizontally
//
//)
//{
//    Box(
//        modifier = Modifier
//            .size(100.dp)
//            .background(Color(0xFFFF0000))
//    )
//    Box(
//        modifier = Modifier
//            .size(100.dp)
//            .background(Color(0x80FF0000))
//    )
//}
