package com.example.mlimi365.ui.screens

import android.widget.Toast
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
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.FileDownload
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mlimi365.model.CropGuide
import com.example.mlimi365.model.FarmingPdf
import com.example.mlimi365.model.FarmingVideo
import com.example.mlimi365.model.FirebaseAuthRepository
import com.example.mlimi365.model.OfflineFarmingRepository
import com.example.mlimi365.ui.components.PaymentModalDialog
import com.example.mlimi365.ui.components.PdfViewerDialog
import com.example.mlimi365.ui.components.YouTubePlayerDialog
import com.example.mlimi365.utils.LanguageManager

private val HomeGreen = Color(0xFF205338)
private val LightGreen = Color(0xFFEDF6F0)
private val DarkText = Color(0xFF111827)
private val MutedText = Color(0xFF64748B)

@Composable
fun CropDetailScreen(
    cropName: String,
    onBack: () -> Unit = {}
) {
    val context = LocalContext.current
    val isNy = remember(LanguageManager.getLanguage(context)) { LanguageManager.isChichewa(context) }
    var isSubscribed by remember { mutableStateOf(FirebaseAuthRepository.isSubscribed(context)) }

    var selectedPdfForPayment by remember { mutableStateOf<FarmingPdf?>(null) }
    var selectedPdfForViewer by remember { mutableStateOf<FarmingPdf?>(null) }
    var showSubscriptionModal by remember { mutableStateOf(false) }
    var selectedVideoForPlayback by remember { mutableStateOf<FarmingVideo?>(null) }

    val crop = remember(cropName) {
        OfflineFarmingRepository.crops.find {
            it.name.equals(cropName, ignoreCase = true) || it.id.equals(cropName, ignoreCase = true)
        } ?: CropGuide(
            id = cropName.lowercase(),
            name = cropName,
            emoji = "🌱",
            category = "General Crop",
            plantingSeason = "Rainy Season",
            plantingGuide = "Prepare soil with the onset of rains and plant certified seeds at recommended depth.",
            spacing = "Follow standard local agronomy spacing guidelines.",
            fertilizer = "Apply basal fertilizer at planting and top-dress with nitrogen during vegetative stage.",
            weeding = "Perform at least two timely weedings during the early growth stages.",
            harvesting = "Harvest when mature and dry to ensure high quality and prevent storage loss."
        )
    }

    val relevantVideos = remember(crop.name, OfflineFarmingRepository.videos.size) {
        val list = OfflineFarmingRepository.videos.filter {
            it.cropTag.equals(crop.name, ignoreCase = true) ||
                    it.title.contains(crop.name, ignoreCase = true)
        }
        if (list.isEmpty()) OfflineFarmingRepository.videos.take(2) else list
    }

    val relevantPdfs = remember(crop.name, crop.category, OfflineFarmingRepository.pdfs.size) {
        val list = OfflineFarmingRepository.pdfs.filter {
            it.category.contains(crop.category, ignoreCase = true) ||
                    it.title.contains(crop.name, ignoreCase = true)
        }
        if (list.isEmpty()) OfflineFarmingRepository.pdfs.take(2) else list
    }

    val displayName = if (isNy && crop.nameNy.isNotBlank()) crop.nameNy else crop.name
    val displayCategory = if (isNy && crop.categoryNy.isNotBlank()) crop.categoryNy else crop.category
    val displaySeason = if (isNy && crop.plantingSeasonNy.isNotBlank()) crop.plantingSeasonNy else crop.plantingSeason

    val plantingText = if (isNy && crop.plantingGuideNy.isNotBlank()) crop.plantingGuideNy else crop.plantingGuide
    val spacingText = if (isNy && crop.spacingNy.isNotBlank()) crop.spacingNy else crop.spacing
    val fertilizerText = if (isNy && crop.fertilizerNy.isNotBlank()) crop.fertilizerNy else crop.fertilizer
    val weedingText = if (isNy && crop.weedingNy.isNotBlank()) crop.weedingNy else crop.weeding
    val harvestingText = if (isNy && crop.harvestingNy.isNotBlank()) crop.harvestingNy else crop.harvesting

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAFCFA))
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // Top Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = DarkText
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = if (isNy) "Chitsogozo cha $displayName" else "$displayName Growing Guide",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = DarkText
            )
        }

        // Scrollable Guide Content
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp)
        ) {
            // Header card with emoji & category
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = LightGreen)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .background(Color.White, RoundedCornerShape(14.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = crop.emoji,
                            fontSize = 36.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {
                        Text(
                            text = displayCategory,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = HomeGreen
                        )

                        Text(
                            text = displayName,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = DarkText
                        )

                        Text(
                            text = if (isNy) "Nthawi: $displaySeason" else "Season: $displaySeason",
                            fontSize = 12.sp,
                            color = MutedText
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            GuideSection(
                title = LanguageManager.getPlantingTitle(context),
                content = plantingText
            )

            Spacer(modifier = Modifier.height(14.dp))

            GuideSection(
                title = LanguageManager.getSpacingTitle(context),
                content = spacingText
            )

            Spacer(modifier = Modifier.height(14.dp))

            GuideSection(
                title = LanguageManager.getFertilizerTitle(context),
                content = fertilizerText
            )

            Spacer(modifier = Modifier.height(14.dp))

            GuideSection(
                title = LanguageManager.getWeedingTitle(context),
                content = weedingText
            )

            Spacer(modifier = Modifier.height(14.dp))

            GuideSection(
                title = LanguageManager.getHarvestingTitle(context),
                content = harvestingText
            )

            Spacer(modifier = Modifier.height(20.dp))

            // =========================================================================
            // SECTION 6: INTEGRATED VIDEO EXPLANATIONS FOR THIS CROP
            // =========================================================================
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.VideoLibrary, contentDescription = null, tint = HomeGreen, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isNy) "6. Makanema a Chitsogozo ($displayName)" else "6. Video Explanations for $displayName",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkText
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            if (relevantVideos.isEmpty()) {
                Text(
                    text = if (isNy) "Palibe kanema wa $displayName alipo pompano." else "No video demonstrations available for $displayName yet.",
                    fontSize = 13.sp,
                    color = MutedText
                )
            } else {
                relevantVideos.forEach { video ->
                    CropVideoItemCard(
                        video = video,
                        isSubscribed = isSubscribed,
                        onPlay = {
                            if (isSubscribed || !video.isPremium) {
                                selectedVideoForPlayback = video
                            } else {
                                showSubscriptionModal = true
                            }
                        }
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // =========================================================================
            // SECTION 7: INTEGRATED PDF MANUALS FOR THIS CROP
            // =========================================================================
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.PictureAsPdf, contentDescription = null, tint = HomeGreen, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isNy) "7. Mabuku a Ulimi (PDF)" else "7. PDF Manuals for $displayName",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkText
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            if (relevantPdfs.isEmpty()) {
                Text(
                    text = if (isNy) "Palibe mabuku a PDF a $displayName pompano." else "No PDF manuals available for $displayName yet.",
                    fontSize = 13.sp,
                    color = MutedText
                )
            } else {
                relevantPdfs.forEach { pdf ->
                    val hasAccess = isSubscribed || FirebaseAuthRepository.hasPurchasedPdf(context, pdf.id)
                    CropPdfItemCard(
                        pdf = pdf,
                        hasAccess = hasAccess,
                        onDownload = {
                            if (hasAccess) {
                                selectedPdfForViewer = pdf
                            } else {
                                selectedPdfForPayment = pdf
                            }
                        }
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Data Source Citation Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F5F9))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = "Data Source",
                            tint = HomeGreen,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = LanguageManager.getCitationTitle(context),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkText
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = LanguageManager.getCitationBody(context),
                        fontSize = 12.sp,
                        color = MutedText,
                        lineHeight = 17.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }

    // Payment Dialog for PDF or Subscription
    if (showSubscriptionModal || selectedPdfForPayment != null) {
        PaymentModalDialog(
            targetPdf = selectedPdfForPayment,
            onDismiss = {
                showSubscriptionModal = false
                selectedPdfForPayment = null
            },
            onSuccess = {
                isSubscribed = FirebaseAuthRepository.isSubscribed(context)
                showSubscriptionModal = false
                selectedPdfForPayment = null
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

    if (selectedPdfForViewer != null) {
        PdfViewerDialog(
            pdfTitle = selectedPdfForViewer!!.title,
            pdfUrl = selectedPdfForViewer!!.pdfUrl,
            onDismiss = { selectedPdfForViewer = null }
        )
    }
}

@Composable
private fun CropVideoItemCard(
    video: FarmingVideo,
    isSubscribed: Boolean,
    onPlay: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onPlay() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(if (isSubscribed || !video.isPremium) LightGreen else Color(0xFFFEF3C7), RoundedCornerShape(10.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (isSubscribed || !video.isPremium) Icons.Default.PlayArrow else Icons.Default.Lock,
                        contentDescription = "Play Video",
                        tint = if (isSubscribed || !video.isPremium) HomeGreen else Color(0xFFD97706)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(video.title, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkText, maxLines = 1)
                    Text("Duration: ${video.duration} • ${video.cropTag}", fontSize = 11.sp, color = MutedText)
                }
            }

            Button(
                onClick = onPlay,
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isSubscribed || !video.isPremium) HomeGreen else Color(0xFFD97706)
                )
            ) {
                Text(
                    text = if (isSubscribed || !video.isPremium) "Watch" else "Unlock Pass",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
private fun CropPdfItemCard(
    pdf: FarmingPdf,
    hasAccess: Boolean,
    onDownload: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onDownload() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(if (hasAccess) LightGreen else Color(0xFFFEF3C7), RoundedCornerShape(10.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.PictureAsPdf,
                        contentDescription = "PDF Manual",
                        tint = if (hasAccess) HomeGreen else Color(0xFFD97706)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(pdf.title, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkText, maxLines = 1)
                    Text("${pdf.fileSize} • " + (if (hasAccess) "Unlocked" else "MWK ${pdf.priceMwk.toInt()}"), fontSize = 11.sp, color = MutedText)
                }
            }

            IconButton(onClick = onDownload) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(if (hasAccess) HomeGreen else Color(0xFFD97706), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (hasAccess) Icons.Default.FileDownload else Icons.Default.Lock,
                        contentDescription = "Download",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun GuideSection(
    title: String,
    content: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = DarkText
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = content,
                fontSize = 14.sp,
                color = MutedText,
                lineHeight = 20.sp
            )
        }
    }
}
