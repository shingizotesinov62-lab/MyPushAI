package uz.mypush.ai.ui.screens

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import uz.mypush.ai.ui.theme.Black
import uz.mypush.ai.ui.theme.Green
import uz.mypush.ai.ui.theme.TextGray
import uz.mypush.ai.ui.theme.TextWhite

@Composable
fun HomeScreen(onStart: () -> Unit) {
    val pulse = rememberInfiniteTransition(label = "pulse")
    val scale by pulse.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(tween(1400), RepeatMode.Reverse),
        label = "scale"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("MyPush AI", fontSize = 34.sp, fontWeight = FontWeight.Bold, color = Green)
        Spacer(Modifier.height(6.dp))
        Text(
            "Push-up mashqlaringizni sun'iy intellekt sanaydi",
            color = TextGray,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(48.dp))
        Box(contentAlignment = Alignment.Center) {
            Box(
                Modifier
                    .size(180.dp)
                    .scale(scale)
                    .background(Green.copy(alpha = 0.15f), CircleShape)
            )
            Box(
                Modifier
                    .size(130.dp)
                    .background(Green, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text("0", fontSize = 56.sp, fontWeight = FontWeight.Bold, color = Black)
            }
        }
        Spacer(Modifier.height(48.dp))
        Button(
            onClick = onStart,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Green, contentColor = Black)
        ) {
            Text("Mashqni boshlash", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun PlaceholderScreen(title: String, note: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(title, fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Green)
        Spacer(Modifier.height(8.dp))
        Text(note, color = TextGray, textAlign = TextAlign.Center)
    }
}

@Composable
fun WorkoutScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Mashq", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Green)
        Spacer(Modifier.height(8.dp))
        Text(
            "Kamera va pose detection 3-bosqichda qo'shiladi",
            color = TextWhite,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(24.dp))
        TextButton(onClick = onBack) {
            Text("Orqaga", color = Green, fontSize = 16.sp)
        }
    }
}
