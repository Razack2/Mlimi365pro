package com.example.mlimi365.ui.screens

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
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
import com.example.mlimi365.model.FarmingVideo
import com.example.mlimi365.model.FirebaseAuthRepository
import com.example.mlimi365.model.FirebaseReminderRepository
import com.example.mlimi365.model.OfflineFarmingRepository
import com.example.mlimi365.ui.components.PaymentModalDialog
import com.example.mlimi365.ui.components.YouTubePlayerDialog
import com.example.mlimi365.utils.LanguageManager

private val HomeGreen = Color(0xFF205338)
private val DarkText = Color(0xFF111827)
private val MutedText = Color(0xFF64748B)

@Composable
fun VideosScreen(
    onBack: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onCalendarClick: () -> Unit = {},
    onSearchClick: () -> Unit = {},
    onReminderClick: () -> Unit = {}
) {
    val context = LocalContext.current
    var isSubscribed by remember { mutableStateOf(FirebaseAuthRepository.isSubscribed(context)) }
    var searchQuery by remember { mutableStateOf("") }
    var showPaymentModal by remember { mutableStateOf(false) }
    var selectedVideoForPlayback by remember { mutableStateOf<FarmingVideo?>(null) }

    val videoList = remember { mutableStateListOf<FarmingVideo>().apply { addAll(OfflineFarmingRepository.videos) } }

    LaunchedEffect(Unit) {
        FirebaseReminderRepository.fetchVideosFromRemote { remoteList ->
            remoteList.forEach { video ->
                val index = OfflineFarmingRepository.videos.indexOfFirst { it.id == video.id }
                if (index >= 0) {
                    OfflineFarmingRepository.videos[index] = video
                } else {
                    OfflineFarmingRepository.videos.add(0, video)
                }
            }
            videoList.clear()
            videoList.addAll(OfflineFarmingRepository.videos)
        }
    }

    val filteredVideos = remember(searchQuery, videoList.size) {
        if (searchQuery.isBlank()) videoList
        else videoList.filter {
            it.title.contains(searchQuery, ignoreCase = true) ||
                    it.cropTag.contains(searchQuery, ignoreCase = true)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAFCFA))
            .statusBarsPadding()
    ) {
        // Top Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = DarkText)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(
                    text = "Video Explanations",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = DarkText
                )
                Text(
                    text = "Step-by-step agronomic video demonstrations",
                    fontSize = 12.sp,
                    color = MutedText
                )
            }
        }

        // Subscription Banner if Not Subscribed
        if (!isSubscribed) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .clickable { showPaymentModal = true },
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFEF3C7)),
                border = BorderStroke(1.dp, Color(0xFFF59E0B))
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                        Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFD97706), modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text("Unlock All Videos & PDF Downloads", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF92400E))
                            Text("MWK 5,000 / Month • Unlimited Access", fontSize = 12.sp, color = Color(0xFFB45309))
                        }
                    }

                    Button(
                        onClick = { showPaymentModal = true },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD97706))
                    ) {
                        Text("Subscribe", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp)
        ) {
            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Search video guides (e.g. Maize, Armyworm)...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = HomeGreen,
                    unfocusedBorderColor = Color(0xFFCBD5E1),
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filteredVideos) { video ->
                    VideoCardItem(
                        video = video,
                        isSubscribed = isSubscribed,
                        onPlayClick = {
                            if (isSubscribed || !video.isPremium) {
                                selectedVideoForPlayback = video
                            } else {
                                showPaymentModal = true
                            }
                        }
                    )
                }
            }
        }

        // Bottom Navigation
        VideosBottomNavigation(
            onHomeClick = onHomeClick,
            onCalendarClick = onCalendarClick,
            onSearchClick = onSearchClick,
            onReminderClick = onReminderClick
        )
    }

    if (showPaymentModal) {
        PaymentModalDialog(
            targetPdf = null,
            onDismiss = { showPaymentModal = false },
            onSuccess = {
                isSubscribed = true
                showPaymentModal = false
            }
        )
    }

    if (selectedVideoForPlayback != null) {
        YouTubePlayerDialog(
            videoTitle = selectedVideoForPlayback!!.title,
            videoUrl = selectedVideoForPlayback!!.videoUrl,
            onDismiss = { selectedVideoForPlayback = null }
        )
    }
}

@Composable
private fun VideoCardItem(
    video: FarmingVideo,
    isSubscribed: Boolean,
    onPlayClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onPlayClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Thumbnail / Header preview
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .background(Color(0xFF1E293B), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .background(if (isSubscribed || !video.isPremium) HomeGreen else Color(0xFFD97706), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isSubscribed || !video.isPremium) Icons.Default.PlayArrow else Icons.Default.Lock,
                            contentDescription = "Play Video",
                            tint = Color.White,
                            modifier = Modifier.size(32.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Duration: ${video.duration}",
                        fontSize = 11.sp,
                        color = Color.White.copy(alpha = 0.8f),
                        fontWeight = FontWeight.SemiBold
                    )
                }

                // Tag Chip
                Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(10.dp)
                        .background(HomeGreen, RoundedCornerShape(6.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(video.cropTag, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(video.title, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkText)
            Spacer(modifier = Modifier.height(4.dp))
            Text(video.description, fontSize = 13.sp, color = MutedText, maxLines = 2)

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.VideoLibrary, contentDescription = null, tint = HomeGreen, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (isSubscribed || !video.isPremium) "Unlocked • Watch In App" else "Requires MWK 5,000/mo Subscription",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isSubscribed || !video.isPremium) HomeGreen else Color(0xFFD97706)
                    )
                }

                Button(
                    onClick = onPlayClick,
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isSubscribed || !video.isPremium) HomeGreen else Color(0xFFD97706)
                    )
                ) {
                    Text(if (isSubscribed || !video.isPremium) "Watch Video" else "Unlock Pass", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun VideosBottomNavigation(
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
        NavigationItem(icon = Icons.Default.Home, label = LanguageManager.getHomeNavLabel(context), onClick = onHomeClick)
        NavigationItem(icon = Icons.Default.CalendarMonth, label = LanguageManager.getCalendarNavLabel(context), onClick = onCalendarClick)
        NavigationItem(icon = Icons.Default.Search, label = LanguageManager.getSearchNavLabel(context), onClick = onSearchClick)
        NavigationItem(icon = Icons.Default.Notifications, label = LanguageManager.getRemindersNavLabel(context), onClick = onReminderClick)
    }
}

@Composable
private fun NavigationItem(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable { onClick() }) {
        Icon(imageVector = icon, contentDescription = label, tint = Color(0xFF94A3B8), modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.height(3.dp))
        Text(text = label, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF94A3B8))
    }
}
