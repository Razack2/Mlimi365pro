package com.example.mlimi365.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mlimi365.R
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onFinished: () -> Unit
) {
    LaunchedEffect(Unit) {
        delay(2500)
        onFinished()
    }

    val bgColor = Color(0xFFFAFBF9)
    val titleColor = Color(0xFF153E26)
    val subtitleColor = Color(0xFF586F62)
    val homeIndicatorColor = Color(0xFF1A3822).copy(alpha = 0.7f)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bgColor)
            .safeDrawingPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    top = 50.dp,
                    start = 24.dp,
                    end = 24.dp
                ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // 1. OFFICIAL MLIMI365 LOGO IMAGE
            Image(
                painter = painterResource(id = R.drawable.app_logo),
                contentDescription = "Mlimi365 Logo",
                modifier = Modifier
                    .size(130.dp)
                    .clip(RoundedCornerShape(28.dp))
            )

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            // 2. APP NAME
            Text(
                text = "Mlimi365",
                fontSize = 36.sp,
                fontWeight = FontWeight.ExtraBold,
                color = titleColor,
                textAlign = TextAlign.Center,
                letterSpacing = (-0.5).sp
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            // 3. APP DESCRIPTION
            Text(
                text = "Farm Season & Crop Guide",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = titleColor,
                textAlign = TextAlign.Center
            )

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            Text(
                text = "Better decisions.\nHealthier harvests.",
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = subtitleColor,
                textAlign = TextAlign.Center,
                lineHeight = 22.sp
            )

            // 4. LOADING INDICATOR
            Spacer(
                modifier = Modifier.height(24.dp)
            )

            CircularProgressIndicator(
                modifier = Modifier.size(32.dp),
                color = Color(0xFF205338),
                strokeWidth = 3.dp
            )

            Spacer(
                modifier = Modifier.height(10.dp)
            )

            Text(
                text = "Loading...",
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = subtitleColor
            )
        }

        // BOTTOM LANDSCAPE
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(380.dp)
        ) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 16.dp)
                    .size(80.dp)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                Color(0xFFFBE8A4).copy(alpha = 0.9f),
                                Color(0xFFFBE8A4).copy(alpha = 0f)
                            )
                        ),
                        shape = CircleShape
                    )
            )

            androidx.compose.foundation.Canvas(
                modifier = Modifier.fillMaxSize()
            ) {
                val scaleX = size.width / 390f
                val scaleY = size.height / 410f

                val layer1 = Path().apply {
                    moveTo(-20f * scaleX, 220f * scaleY)
                    quadraticTo(90f * scaleX, 180f * scaleY, 200f * scaleX, 205f * scaleY)
                    quadraticTo(310f * scaleX, 230f * scaleY, 410f * scaleX, 190f * scaleY)
                    lineTo(410f * scaleX, 410f * scaleY)
                    lineTo(-20f * scaleX, 410f * scaleY)
                    close()
                }
                drawPath(layer1, color = Color(0xFFC5DDBB).copy(alpha = 0.6f))

                val layer2 = Path().apply {
                    moveTo(-10f * scaleX, 240f * scaleY)
                    quadraticTo(110f * scaleX, 215f * scaleY, 230f * scaleX, 245f * scaleY)
                    quadraticTo(350f * scaleX, 275f * scaleY, 410f * scaleX, 210f * scaleY)
                    lineTo(410f * scaleX, 410f * scaleY)
                    lineTo(-10f * scaleX, 410f * scaleY)
                    close()
                }
                drawPath(layer2, color = Color(0xFF9ECB96))
            }

            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 12.dp)
                    .width(128.dp)
                    .height(4.dp)
                    .background(
                        homeIndicatorColor,
                        RoundedCornerShape(2.dp)
                    )
            )
        }
    }
}

@Preview(
    showBackground = true,
    device = "id:pixel_5"
)
@Composable
fun SplashScreenPreview() {
    SplashScreen(
        onFinished = {}
    )
}
