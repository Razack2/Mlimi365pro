package com.example.mlimi365.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

private val BrandGreen = Color(0xFF326244)
private val BrandDark = Color(0xFF143121)
private val BrandMuted = Color(0xFF5E7265)
private val Background = Color(0xFFFAFCFA)
private val InactiveDot = Color(0xFFD4DED8)

private data class OnboardingItem(
    val title: String,
    val description: String,
    val illustrationType: Int
)

private val onboardingPages = listOf(
    OnboardingItem(
        title = "Plan Your Farming\nSeason",
        description = "January to December farming calendar showing important farming periods and suitable crops.",
        illustrationType = 0
    ),
    OnboardingItem(
        title = "Seasonal Farming\nReminders",
        description = "Get timely reminders for important seasonal farming activities like planting, fertilizing, and weeding.",
        illustrationType = 1
    ),
    OnboardingItem(
        title = "Crop Growing\nGuides",
        description = "Detailed guidance on planting, spacing, fertilizer application, weeding, and harvesting.",
        illustrationType = 2
    ),
    OnboardingItem(
        title = "Search Crops &\nInformation",
        description = "Quickly search for any crop and access its complete growing guide anytime.",
        illustrationType = 3
    ),
    OnboardingItem(
        title = "100% Offline\nAccess",
        description = "Access all main farming information offline without needing continuous internet connectivity.",
        illustrationType = 4
    )
)

@Composable
fun OnboardingScreen(
    onNext: () -> Unit = {},
    onSkip: () -> Unit = {}
) {
    val pagerState = rememberPagerState(pageCount = { onboardingPages.size })
    val coroutineScope = rememberCoroutineScope()
    val currentPageData = onboardingPages[pagerState.currentPage]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 28.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(10.dp))

        // Scrollable Pager containing circular functional illustrations
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        ) { page ->
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                // Circular illustration container
                Box(
                    modifier = Modifier
                        .size(260.dp)
                        .background(Color(0xFFE8F1EB), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    FunctionIllustration(
                        type = onboardingPages[page].illustrationType,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Title
        Text(
            text = currentPageData.title,
            color = BrandDark,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 30.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Description
        Text(
            text = currentPageData.description,
            color = BrandMuted,
            fontSize = 14.sp,
            lineHeight = 20.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Page indicators
        RowDots(
            currentPage = pagerState.currentPage,
            pageCount = onboardingPages.size
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Next button
        Button(
            onClick = {
                if (pagerState.currentPage < onboardingPages.size - 1) {
                    coroutineScope.launch {
                        pagerState.animateScrollToPage(pagerState.currentPage + 1)
                    }
                } else {
                    onNext()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = BrandGreen
            )
        ) {
            Text(
                text = if (pagerState.currentPage == onboardingPages.size - 1) "Get Started" else "Next",
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White
            )
        }
    }
}

@Composable
private fun RowDots(
    currentPage: Int,
    pageCount: Int
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (i in 0 until pageCount) {
            val isActive = i == currentPage
            Box(
                modifier = Modifier
                    .size(if (isActive) 22.dp else 8.dp, 8.dp)
                    .background(
                        color = if (isActive) BrandGreen else InactiveDot,
                        shape = RoundedCornerShape(4.dp)
                    )
            )
        }
    }
}

@Composable
private fun FunctionIllustration(
    type: Int,
    modifier: Modifier = Modifier
) {
    Canvas(
        modifier = modifier
    ) {
        val w = size.width
        val h = size.height

        when (type) {
            0 -> {
                // Calendar icon illustration
                drawRoundRect(
                    color = Color(0xFF143121),
                    topLeft = Offset(w * 0.15f, h * 0.2f),
                    size = Size(w * 0.7f, h * 0.7f),
                    cornerRadius = CornerRadius(12f, 12f)
                )
                drawRoundRect(
                    color = Color(0xFF326244),
                    topLeft = Offset(w * 0.15f, h * 0.2f),
                    size = Size(w * 0.7f, h * 0.2f),
                    cornerRadius = CornerRadius(12f, 12f)
                )
                // Grid dots
                val dotRadius = w * 0.04f
                for (row in 0..2) {
                    for (col in 0..2) {
                        drawCircle(
                            color = Color(0xFFD4DED8),
                            radius = dotRadius,
                            center = Offset(w * (0.3f + col * 0.2f), h * (0.5f + row * 0.15f))
                        )
                    }
                }
            }
            1 -> {
                // Bell / Notification icon illustration
                val path = Path().apply {
                    moveTo(w * 0.5f, h * 0.15f)
                    quadraticBezierTo(w * 0.8f, h * 0.15f, w * 0.8f, h * 0.6f)
                    lineTo(w * 0.85f, h * 0.75f)
                    lineTo(w * 0.15f, h * 0.75f)
                    lineTo(w * 0.2f, h * 0.6f)
                    quadraticBezierTo(w * 0.2f, h * 0.15f, w * 0.5f, h * 0.15f)
                    close()
                }
                drawPath(path, color = Color(0xFF326244))
                drawCircle(color = Color(0xFF143121), radius = w * 0.08f, center = Offset(w * 0.5f, h * 0.85f))
            }
            2 -> {
                // Sprout / Crop guide icon illustration
                drawCircle(color = Color(0xFF326244), radius = w * 0.35f, center = Offset(w * 0.5f, h * 0.6f))
                val leafPath = Path().apply {
                    moveTo(w * 0.5f, h * 0.7f)
                    quadraticBezierTo(w * 0.2f, h * 0.4f, w * 0.3f, h * 0.2f)
                    quadraticBezierTo(w * 0.5f, h * 0.4f, w * 0.5f, h * 0.7f)
                    close()
                }
                drawPath(leafPath, color = Color(0xFF5E7265))
            }
            3 -> {
                // Magnifying glass search icon illustration
                drawCircle(color = Color(0xFF326244), radius = w * 0.25f, center = Offset(w * 0.45f, h * 0.45f), style = androidx.compose.ui.graphics.drawscope.Stroke(width = w * 0.08f))
                drawLine(
                    color = Color(0xFF326244),
                    start = Offset(w * 0.62f, h * 0.62f),
                    end = Offset(w * 0.85f, h * 0.85f),
                    strokeWidth = w * 0.08f,
                    cap = androidx.compose.ui.graphics.StrokeCap.Round
                )
            }
            4 -> {
                // Offline cloud sync shield icon illustration
                drawRoundRect(
                    color = Color(0xFF326244),
                    topLeft = Offset(w * 0.2f, h * 0.25f),
                    size = Size(w * 0.6f, h * 0.5f),
                    cornerRadius = CornerRadius(16f, 16f)
                )
                drawCircle(color = Color(0xFFFAFCFA), radius = w * 0.12f, center = Offset(w * 0.5f, h * 0.5f))
            }
        }
    }
}
