package com.example.healthy

import android.os.Bundle
import android.view.RoundedCorner
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        setContent {
            Welcomescreen()
        }
    }
}

@Composable
fun Welcomescreen(){
    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Image(
            painter = painterResource(id = R.drawable.welcomescreen),
            contentDescription = null,
            modifier = Modifier.size(160.dp).offset(y=220.dp)
        )
        Spacer(modifier = Modifier.size(260.dp))
        Text(
            text = "Firts Skin",
            fontSize = 40.sp,
            minLines = 2,
            color = Color.Blue,
            fontStyle = FontStyle.Italic,
        )
        Spacer(modifier = Modifier.size(100.dp))
        Button(onClick={ }, modifier = Modifier.size(width = 210.dp, height = 50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Blue
            ),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                text = "Log in",
                color = Color.White,
                fontSize = 24.sp
            )
        }
        Spacer(modifier = Modifier.size(30.dp))
        Button(onClick = {}, modifier = Modifier.size(width = 210.dp, height = 50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Gray
            ),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                text = "Sign up",
                fontSize = 24.sp,
                color = Color.Red
            )
        }

    }
}

@Preview(showBackground = true)
@Composable
fun Previewscreen() {
    Welcomescreen()
}
