package com.myproject.linmtrans.features.feature_splash

import android.window.SplashScreen
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.myproject.linmtrans.R

@Composable
fun SplashScreen ( onLetsGoClicked: () -> Unit ) {
    Scaffold() { innerPadding ->
        Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            Surface(
                    modifier = Modifier.fillMaxWidth().fillMaxHeight(0.5f),
                    shape = RoundedCornerShape(bottomStart = 50.dp, bottomEnd = 50.dp),
                    color = Color(0xFFD0D4FF),
            ) {
                Image(
                    painter = painterResource(id = R.drawable.background),
                    contentDescription = "Background Image",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }

            Column(modifier = Modifier.fillMaxWidth().padding(24.dp)) {
                Text(text = "Jelajahi Kota\nBersama Kami", style = MaterialTheme.typography.headlineLarge)

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Temukan jadwal bus, lokasi terminal terdekat,\ndan nikmati perjalanan antarkota dengan nyaman.\nMulai perjalanan terbaikmu hari ini!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = onLetsGoClicked,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF735BF2)),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(text = "Mulai Sekarang!", fontSize = 16.sp, color = Color.White)

                    Spacer(modifier = Modifier.width(8.dp))

                    Icon(imageVector = Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Arrow Forward", tint = Color.White)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    SplashScreen(onLetsGoClicked = {})
}