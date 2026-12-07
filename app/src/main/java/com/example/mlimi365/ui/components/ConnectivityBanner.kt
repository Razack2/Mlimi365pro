package com.example.mlimi365.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun ConnectivityBanner(
    isOnline: Boolean,
    onBackOnline: () -> Unit = {},
) {
    // Only show "Back online" if we were previously offline
    var wasOffline by remember { mutableStateOf(value = !isOnline) }
    var showBackOnline by remember { mutableStateOf(value = false) }

    LaunchedEffect(isOnline) {
        if (!isOnline) {
            wasOffline = true
            showBackOnline = false
        } else {
            if (wasOffline) {
                showBackOnline = true
                onBackOnline()
                delay(3500.milliseconds)
                showBackOnline = false
                wasOffline = false
            }
        }
    }

    val isVisible = !isOnline || showBackOnline

    AnimatedVisibility(
        visible = isVisible,
        enter = expandVertically(
            animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        ) + fadeIn(),
        exit = shrinkVertically(
            animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        ) + fadeOut(),
    ) {
        val backgroundColor = if (!isOnline) Color(0xFFB45309) else Color(0xFF15803D)
        val text = if (!isOnline) {
            "You are offline • Offline mode active"
        } else {
            "Back online • Connection restored"
        }
        val icon = if (!isOnline) Icons.Default.CloudOff else Icons.Default.CheckCircle

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .consumeWindowInsets(WindowInsets.statusBars),
            color = backgroundColor,
            shadowElevation = 4.dp,
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 7.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(16.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = text,
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                )
            }
        }
    }
}
