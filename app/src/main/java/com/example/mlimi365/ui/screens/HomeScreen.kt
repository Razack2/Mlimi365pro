package com.example.mlimi365.ui.screens

import android.content.Context
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mlimi365.model.FirebaseAuthRepository
import com.example.mlimi365.model.OfflineFarmingRepository
import com.example.mlimi365.utils.LanguageManager
import java.util.Calendar

private val HomeGreen = Color(0xFF205338)
private val LightGreen = Color(0xFFEDF6F0)
private val DarkText = Color(0xFF111827)
private val MutedText = Color(0xFF64748B)

@Composable
fun HomeScreen(
    onCalendarClick: () -> Unit = {},
    onSearchClick: () -> Unit = {},
    onReminderClick: () -> Unit = {},
    onCropGuidesClick: () -> Unit = {},
    onAccountClick: () -> Unit = {},
    onCropClick: (String) -> Unit = {},
    onVideosClick: () -> Unit = {},
    onPdfsClick: () -> Unit = {}
) {
    val context = LocalContext.current
    var showLanguageDialog by remember { mutableStateOf(false) }
    var currentLang by remember { mutableStateOf(LanguageManager.getLanguage(context)) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .statusBarsPadding()
    ) {
        // Main scrollable content
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
        ) {

            Spacer(modifier = Modifier.height(16.dp))

            // Greeting & Header Action Bar with Language Switcher
            GreetingHeader(
                onAccountClick = onAccountClick,
                onLanguageClick = { showLanguageDialog = true },
                currentLang = currentLang
            )

            Spacer(modifier = Modifier.height(18.dp))

            // Current farming period card
            CurrentPeriodCard(
                onClick = onCalendarClick
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Videos & PDFs Quick Action Cards
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Video Explanations Card
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onVideosClick() },
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFEF3C7)),
                    border = BorderStroke(1.dp, Color(0xFFF59E0B))
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(Color(0xFFD97706), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.VideoLibrary, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = if (LanguageManager.isChichewa(context)) "Makanema" else "Video Guides",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF92400E)
                            )
                            Text(
                                text = if (LanguageManager.isChichewa(context)) "Maphunziro" else "Watch Demos",
                                fontSize = 11.sp,
                                color = Color(0xFFB45309)
                            )
                        }
                    }
                }

                // PDF Manuals Card
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onPdfsClick() },
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = LightGreen),
                    border = BorderStroke(1.dp, HomeGreen)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(HomeGreen, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.PictureAsPdf, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = if (LanguageManager.isChichewa(context)) "Mabuku PDF" else "PDF Manuals",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = HomeGreen
                            )
                            Text(
                                text = if (LanguageManager.isChichewa(context)) "Koperani" else "Download Guides",
                                fontSize = 11.sp,
                                color = Color(0xFF2E6D49)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Recommended crops header with View All button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = LanguageManager.getRecommendedCropsTitle(context),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )

                Text(
                    text = LanguageManager.getViewAllLabel(context),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = HomeGreen,
                    modifier = Modifier.clickable { onCropGuidesClick() }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            RecommendedCrops(
                onCropClick = onCropClick
            )

            Spacer(modifier = Modifier.height(20.dp))

            HomeQuizCard()

            Spacer(modifier = Modifier.height(16.dp))

            HomeSuccessStoriesSection()

            Spacer(modifier = Modifier.height(20.dp))

            // Reminder
            ReminderCard(
                onClick = onReminderClick
            )

            Spacer(modifier = Modifier.height(20.dp))

            // View crop guides button
            Button(
                onClick = onCropGuidesClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(11.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = HomeGreen
                )
            ) {
                Text(
                    text = LanguageManager.getViewCropGuidesButton(context),
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        // Bottom navigation
        HomeBottomNavigation(
            onHomeClick = {},
            onCalendarClick = onCalendarClick,
            onSearchClick = onSearchClick,
            onReminderClick = onReminderClick
        )
    }

    if (showLanguageDialog) {
        LanguageSelectionDialog(
            onDismiss = { showLanguageDialog = false },
            onLanguageSelected = { selected ->
                currentLang = selected
                showLanguageDialog = false
            }
        )
    }
}

@Composable
private fun GreetingHeader(
    onAccountClick: () -> Unit = {},
    onLanguageClick: () -> Unit = {},
    currentLang: String = "en"
) {
    val context = LocalContext.current

    val greetingText = remember(currentLang) {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        when (hour) {
            in 5..11 -> LanguageManager.getGreetingMorning(context)
            in 12..16 -> LanguageManager.getGreetingAfternoon(context)
            in 17..21 -> LanguageManager.getGreetingEvening(context)
            else -> LanguageManager.getGreetingNight(context)
        }
    }

    val userName = remember(currentLang) {
        FirebaseAuthRepository.getDisplayName(context).ifBlank { LanguageManager.getGreetingFarmerFallback(context) }
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = greetingText,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF64748B)
            )

            Text(
                text = "$userName!",
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF111827)
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // Language Switcher Button with Globe Icon
            Box(
                modifier = Modifier
                    .background(Color(0xFFEDF6F0), RoundedCornerShape(20.dp))
                    .clickable { onLanguageClick() }
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Language,
                        contentDescription = "Switch Language",
                        tint = HomeGreen,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = if (LanguageManager.isChichewa(context)) "Chichewa" else "English",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = HomeGreen
                    )
                }
            }

            IconButton(
                onClick = onAccountClick,
                modifier = Modifier.size(38.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(Color(0xFFEDF6F0), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "My Account",
                        tint = HomeGreen,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun LanguageSelectionDialog(
    onDismiss: () -> Unit,
    onLanguageSelected: (String) -> Unit
) {
    val context = LocalContext.current
    val currentLang = LanguageManager.getLanguage(context)

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        titleContentColor = DarkText,
        textContentColor = DarkText,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Language,
                    contentDescription = null,
                    tint = HomeGreen,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (LanguageManager.isChichewa(context)) "Sankhani Chilankhulo" else "Select Language",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = DarkText
                )
            }
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // English Option
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            LanguageManager.setLanguage(context, "en")
                            onLanguageSelected("en")
                        },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (currentLang == "en") Color(0xFFEDF6F0) else Color(0xFFF1F5F9)
                    ),
                    border = if (currentLang == "en") BorderStroke(1.5.dp, HomeGreen) else null
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "🇬🇧", fontSize = 20.sp)
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = "English",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = DarkText
                            )
                        }
                        if (currentLang == "en") {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = "Selected",
                                tint = HomeGreen,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                }

                // Chichewa Option
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            LanguageManager.setLanguage(context, "ny")
                            onLanguageSelected("ny")
                        },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (currentLang == "ny") Color(0xFFEDF6F0) else Color(0xFFF1F5F9)
                    ),
                    border = if (currentLang == "ny") BorderStroke(1.5.dp, HomeGreen) else null
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "🇲🇼", fontSize = 20.sp)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "Chichewa",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = DarkText
                                )
                                Text(
                                    text = "Chinyanja",
                                    fontSize = 12.sp,
                                    color = MutedText
                                )
                            }
                        }
                        if (currentLang == "ny") {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = "Selected",
                                tint = HomeGreen,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {},
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(
                    text = if (LanguageManager.isChichewa(context)) "Lekani" else "Cancel",
                    color = HomeGreen,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    )
}

@Composable
private fun CurrentPeriodCard(
    onClick: () -> Unit
) {
    val context = LocalContext.current
    val period = remember(LanguageManager.getLanguage(context)) { getCurrentFarmingPeriod(context) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = LightGreen,
                shape = RoundedCornerShape(16.dp)
            )
            .clickable { onClick() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(48.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = period.emoji,
                    fontSize = 30.sp
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column {
                Text(
                    text = LanguageManager.getCurrentPeriodLabel(context),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2E6D49)
                )

                Text(
                    text = period.title,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )

                Text(
                    text = period.dateRange,
                    fontSize = 13.sp,
                    color = MutedText
                )
            }
        }

        Icon(
            imageVector = Icons.Default.ChevronRight,
            contentDescription = "View period",
            tint = MutedText,
            modifier = Modifier.size(22.dp)
        )
    }
}

@Composable
private fun RecommendedCrops(
    onCropClick: (String) -> Unit
) {
    val context = LocalContext.current
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        CropItem(
            name = LanguageManager.getLocalizedCropName(context, "Maize"),
            emoji = "🌽",
            background = Color(0xFFEAF3EB),
            modifier = Modifier.weight(1f),
            onClick = { onCropClick("Maize") }
        )

        CropItem(
            name = LanguageManager.getLocalizedCropName(context, "Beans"),
            emoji = "🫘",
            background = Color(0xFFE6EFF3),
            modifier = Modifier.weight(1f),
            onClick = { onCropClick("Beans") }
        )

        CropItem(
            name = LanguageManager.getLocalizedCropName(context, "Groundnuts"),
            emoji = "🥜",
            background = Color(0xFFFBF0E4),
            modifier = Modifier.weight(1f),
            onClick = { onCropClick("Groundnuts") }
        )

        CropItem(
            name = LanguageManager.getLocalizedCropName(context, "Soybeans"),
            emoji = "🌱",
            background = Color(0xFFE8F3EA),
            modifier = Modifier.weight(1f),
            onClick = { onCropClick("Soybeans") }
        )
    }
}

@Composable
private fun CropItem(
    name: String,
    emoji: String,
    background: Color,
    modifier: Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(72.dp)
                .background(
                    color = background,
                    shape = RoundedCornerShape(12.dp)
                )
                .clickable { onClick() },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = emoji,
                fontSize = 30.sp
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = name,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF334155)
        )
    }
}

@Composable
private fun ReminderCard(
    onClick: () -> Unit
) {
    val context = LocalContext.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color.White,
                RoundedCornerShape(16.dp)
            )
            .clickable { onClick() }
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(
                        Color(0xFFFAEBD7),
                        RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = "Reminder",
                    tint = Color(0xFF925528),
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = LanguageManager.getTodaysReminderTitle(context),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F172A)
                )

                Text(
                    text = LanguageManager.getTodaysReminderBody(context),
                    fontSize = 13.sp,
                    color = Color(0xFF475569)
                )

                Text(
                    text = LanguageManager.getTapToViewDetails(context),
                    fontSize = 11.sp,
                    color = Color(0xFF94A3B8)
                )
            }
        }

        Icon(
            imageVector = Icons.Default.ChevronRight,
            contentDescription = "View reminder",
            tint = Color(0xFF94A3B8)
        )
    }
}

@Composable
private fun HomeBottomNavigation(
    onHomeClick: () -> Unit,
    onCalendarClick: () -> Unit,
    onSearchClick: () -> Unit,
    onReminderClick: () -> Unit
) {
    val context = LocalContext.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .navigationBarsPadding()
            .padding(horizontal = 24.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        NavigationItem(
            icon = Icons.Default.Home,
            label = LanguageManager.getHomeNavLabel(context),
            active = true,
            onClick = onHomeClick
        )

        NavigationItem(
            icon = Icons.Default.CalendarMonth,
            label = LanguageManager.getCalendarNavLabel(context),
            active = false,
            onClick = onCalendarClick
        )

        NavigationItem(
            icon = Icons.Default.Search,
            label = LanguageManager.getSearchNavLabel(context),
            active = false,
            onClick = onSearchClick
        )

        NavigationItem(
            icon = Icons.Default.Notifications,
            label = LanguageManager.getRemindersNavLabel(context),
            active = false,
            onClick = onReminderClick
        )
    }
}

@Composable
private fun NavigationItem(
    icon: ImageVector,
    label: String,
    active: Boolean,
    onClick: () -> Unit
) {
    val color = if (active) HomeGreen else Color(0xFF94A3B8)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = color,
            modifier = Modifier.size(24.dp)
        )

        Spacer(modifier = Modifier.height(3.dp))

        Text(
            text = label,
            fontSize = 10.sp,
            fontWeight = if (active) FontWeight.Bold else FontWeight.SemiBold,
            color = color
        )
    }
}

private data class FarmingPeriod(
    val title: String,
    val dateRange: String,
    val emoji: String
)

private fun getCurrentFarmingPeriod(context: Context): FarmingPeriod {
    val month = Calendar.getInstance().get(Calendar.MONTH) // 0 = Jan, 11 = Dec
    val isNy = LanguageManager.isChichewa(context)

    return when (month) {
        Calendar.NOVEMBER, Calendar.DECEMBER, Calendar.JANUARY,
        Calendar.FEBRUARY, Calendar.MARCH, Calendar.APRIL -> FarmingPeriod(
            title = if (isNy) "Nthawi ya Mvula" else "Rainy Season",
            dateRange = "Nov – Apr",
            emoji = "🌧"
        )
        Calendar.MAY, Calendar.JUNE, Calendar.JULY -> FarmingPeriod(
            title = if (isNy) "Nthawi ya Kukolola" else "Harvest Season",
            dateRange = "May – Jul",
            emoji = "🌾"
        )
        else -> FarmingPeriod(
            title = if (isNy) "Nthawi ya Chilimwe" else "Dry Season",
            dateRange = "Aug – Oct",
            emoji = "☀️"
        )
    }
}

@Composable
fun HomeQuizCard() {
    val quizzes = OfflineFarmingRepository.quizzes
    if (quizzes.isEmpty()) return
    val quiz = quizzes.first()

    var selectedOption by remember { mutableStateOf<Int?>(null) }
    var showResult by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = LightGreen),
        border = BorderStroke(1.dp, HomeGreen)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("💡", fontSize = 18.sp)
                Spacer(modifier = Modifier.width(6.dp))
                Text("Farming Quiz of the Day", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = HomeGreen)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(quiz.question, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = DarkText)
            Spacer(modifier = Modifier.height(10.dp))

            val options = listOf(quiz.optionA, quiz.optionB, quiz.optionC, quiz.optionD)
            options.forEachIndexed { index, option ->
                val isSelected = selectedOption == index
                val isCorrect = index == quiz.correctAnswerIndex
                val bgColor = when {
                    showResult && isCorrect -> Color(0xFFD1FAE5)
                    showResult && isSelected -> Color(0xFFFEE2E2)
                    else -> Color.White
                }
                val borderColor = when {
                    showResult && isCorrect -> Color(0xFF059669)
                    showResult && isSelected -> Color(0xFFDC2626)
                    else -> Color(0xFFCBD5E1)
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable {
                            if (!showResult) {
                                selectedOption = index
                                showResult = true
                            }
                        },
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = bgColor),
                    border = BorderStroke(1.dp, borderColor)
                ) {
                    Text(
                        text = "${('A' + index)}) $option",
                        modifier = Modifier.padding(10.dp),
                        fontSize = 13.sp,
                        color = DarkText,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                    )
                }
            }

            if (showResult) {
                Spacer(modifier = Modifier.height(8.dp))
                val correct = selectedOption == quiz.correctAnswerIndex
                Text(
                    text = if (correct) "✅ Correct! Great job." else "❌ Incorrect. ${quiz.explanation}",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (correct) Color(0xFF047857) else Color(0xFFB91C1C)
                )
            }
        }
    }
}

@Composable
fun HomeSuccessStoriesSection() {
    val stories = OfflineFarmingRepository.successStories
    if (stories.isEmpty()) return
    val story = stories.first()

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFEF3C7)),
        border = BorderStroke(1.dp, Color(0xFFF59E0B))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("🌟", fontSize = 18.sp)
                Spacer(modifier = Modifier.width(6.dp))
                Text("Farmer Success Story", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color(0xFF92400E))
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text("\"${story.storyText}\"", fontStyle = androidx.compose.ui.text.font.FontStyle.Italic, fontSize = 13.sp, color = Color(0xFF78350F))
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = "— ${story.farmerName}, ${story.location}", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color(0xFFB45309))
        }
    }
}
