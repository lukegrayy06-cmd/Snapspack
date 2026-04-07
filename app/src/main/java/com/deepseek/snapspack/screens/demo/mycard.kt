package com.deepseek.snapspack.screens.demo

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.deepseek.snapspack.R

@Composable
fun MyCardScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.LightGray)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Profile Image
        Image(
            painter = painterResource(id = R.drawable.snap),
            contentDescription = "Profile Picture",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Name + Email
        Text("Grayy", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        Text("grayy@snapspack.com", fontSize = 16.sp, color = Color.DarkGray)

        Spacer(modifier = Modifier.height(24.dp))

        // Card with membership details
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(6.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Membership Details", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF6200EE))
                Spacer(modifier = Modifier.height(8.dp))
                Text("Joined: April 2026", fontSize = 16.sp)
                Text("Status: Active", fontSize = 16.sp)
                Text("Tier: Premium", fontSize = 16.sp)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Action buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = { /* TODO: Edit Profile */ },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3))
            ) {
                Text("Edit", color = Color.White)
            }
            Button(
                onClick = { /* TODO: Logout */ },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE91E63))
            ) {
                Text("Logout", color = Color.White)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MyCardPreview() {
    MyCardScreen()
}



