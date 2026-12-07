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
import androidx.compose.material.icons.filled.FileDownload
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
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
import com.example.mlimi365.model.FarmingPdf
import com.example.mlimi365.model.FirebaseAuthRepository
import com.example.mlimi365.model.FirebaseReminderRepository
import com.example.mlimi365.model.OfflineFarmingRepository
import com.example.mlimi365.ui.components.PaymentModalDialog
import com.example.mlimi365.ui.components.PdfViewerDialog
import com.example.mlimi365.utils.LanguageManager

private val HomeGreen = Color(0xFF205338)
private val LightGreen = Color(0xFFEDF6F0)
private val DarkText = Color(0xFF111827)
private val MutedText = Color(0xFF64748B)

@Composable
fun PdfGuidesScreen(
    onBack: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onCalendarClick: () -> Unit = {},
    onSearchClick: () -> Unit = {},
    onReminderClick: () -> Unit = {}
) {
    val context = LocalContext.current
    var isSubscribed by remember { mutableStateOf(FirebaseAuthRepository.isSubscribed(context)) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedPdfForPayment by remember { mutableStateOf<FarmingPdf?>(null) }
    var selectedPdfForViewer by remember { mutableStateOf<FarmingPdf?>(null) }

    val pdfList = remember { mutableStateListOf<FarmingPdf>().apply { addAll(OfflineFarmingRepository.pdfs) } }

    LaunchedEffect(Unit) {
        FirebaseReminderRepository.fetchPdfsFromRemote { remoteList ->
            remoteList.forEach { pdf ->
                val index = OfflineFarmingRepository.pdfs.indexOfFirst { it.id == pdf.id }
                if (index >= 0) {
                    OfflineFarmingRepository.pdfs[index] = pdf
                } else {
                    OfflineFarmingRepository.pdfs.add(0, pdf)
                }
            }
            pdfList.clear()
            pdfList.addAll(OfflineFarmingRepository.pdfs)
        }
    }

    val filteredPdfs = remember(searchQuery, pdfList.size) {
        if (searchQuery.isBlank()) pdfList
        else pdfList.filter {
            it.title.contains(searchQuery, ignoreCase = true) ||
                    it.category.contains(searchQuery, ignoreCase = true)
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
                    text = "PDF Farming Manuals",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = DarkText
                )
                Text(
                    text = "Official farming manuals & extension guides",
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
                    .clickable { selectedPdfForPayment = null },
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
                            Text("MWK 5,000 Monthly Pass", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF92400E))
                            Text("Unlimited PDF Downloads & Videos • Or MWK 2,000/PDF", fontSize = 12.sp, color = Color(0xFFB45309))
                        }
                    }

                    Button(
                        onClick = { selectedPdfForPayment = null },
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
                placeholder = { Text("Search manuals (e.g. Maize, PICS Storage)...") },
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
                items(filteredPdfs) { pdf ->
                    val hasAccess = isSubscribed || FirebaseAuthRepository.hasPurchasedPdf(context, pdf.id)
                    PdfCardItem(
                        pdf = pdf,
                        hasAccess = hasAccess,
                        onDownloadClick = {
                            if (hasAccess) {
                                selectedPdfForViewer = pdf
                            } else {
                                selectedPdfForPayment = pdf
                            }
                        }
                    )
                }
            }
        }

        // Bottom Navigation
        PdfBottomNavigation(
            onHomeClick = onHomeClick,
            onCalendarClick = onCalendarClick,
            onSearchClick = onSearchClick,
            onReminderClick = onReminderClick
        )
    }

    if (selectedPdfForPayment != null) {
        PaymentModalDialog(
            targetPdf = selectedPdfForPayment,
            onDismiss = { selectedPdfForPayment = null },
            onSuccess = {
                isSubscribed = FirebaseAuthRepository.isSubscribed(context)
                selectedPdfForPayment = null
            }
        )
    }

    if (selectedPdfForViewer != null) {
        PdfViewerDialog(
            pdfTitle = selectedPdfForViewer!!.title,
            pdfUrl = selectedPdfForViewer!!.pdfUrl,
            onDismiss = { selectedPdfForViewer = null }
        )
    }
}

@Composable
private fun PdfCardItem(
    pdf: FarmingPdf,
    hasAccess: Boolean,
    onDownloadClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onDownloadClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(if (hasAccess) LightGreen else Color(0xFFFEF3C7), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.PictureAsPdf,
                        contentDescription = "PDF Document",
                        tint = if (hasAccess) HomeGreen else Color(0xFFD97706),
                        modifier = Modifier.size(26.dp)
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column {
                    Text(pdf.title, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = DarkText)
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(pdf.description, fontSize = 12.sp, color = MutedText, maxLines = 2)
                    Spacer(modifier = Modifier.height(6.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("${pdf.category} • ${pdf.fileSize}", fontSize = 11.sp, color = MutedText, fontWeight = FontWeight.SemiBold)
                        Spacer(modifier = Modifier.width(8.dp))
                        Box(
                            modifier = Modifier
                                .background(if (hasAccess) LightGreen else Color(0xFFFEF3C7), RoundedCornerShape(6.dp))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = if (hasAccess) "UNLOCKED" else "MWK ${pdf.priceMwk.toInt()}",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (hasAccess) HomeGreen else Color(0xFFB45309)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            IconButton(onClick = onDownloadClick) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(if (hasAccess) HomeGreen else Color(0xFFD97706), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (hasAccess) Icons.Default.FileDownload else Icons.Default.Lock,
                        contentDescription = "Download",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun PdfBottomNavigation(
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
