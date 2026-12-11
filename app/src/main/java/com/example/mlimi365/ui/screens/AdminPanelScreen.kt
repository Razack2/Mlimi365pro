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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Grass
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.QuestionAnswer
import androidx.compose.material.icons.filled.EmojiEvents
import com.example.mlimi365.model.AppUpdateRepository
import com.example.mlimi365.model.QuizItem
import com.example.mlimi365.model.SuccessStoryItem
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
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
import com.example.mlimi365.model.PaymentRequestRepository

private val AdminGreen = Color(0xFF205338)
private val LightGreen = Color(0xFFEDF6F0)
private val DarkText = Color(0xFF111827)
private val MutedText = Color(0xFF64748B)

@Composable
fun AdminPanelScreen(
    onNavigateBack: () -> Unit = {}
) {
    val context = LocalContext.current
    var selectedTab by remember { mutableIntStateOf(0) }

    val cropList = remember { mutableStateListOf<CropGuide>().apply { addAll(OfflineFarmingRepository.crops) } }
    val videoList = remember { mutableStateListOf<FarmingVideo>().apply { addAll(OfflineFarmingRepository.videos) } }
    val pdfList = remember { mutableStateListOf<FarmingPdf>().apply { addAll(OfflineFarmingRepository.pdfs) } }
    val quizList = remember { mutableStateListOf<QuizItem>().apply { addAll(OfflineFarmingRepository.quizzes) } }
    val successStoryList = remember { mutableStateListOf<SuccessStoryItem>().apply { addAll(OfflineFarmingRepository.successStories) } }

    var userSearchQuery by remember { mutableStateOf("") }

    // Dialog states
    var showCropDialog by remember { mutableStateOf(false) }
    var editingCrop by remember { mutableStateOf<CropGuide?>(null) }
    var cropToDelete by remember { mutableStateOf<CropGuide?>(null) }

    var showVideoDialog by remember { mutableStateOf(false) }
    var editingVideo by remember { mutableStateOf<FarmingVideo?>(null) }

    var showPdfDialog by remember { mutableStateOf(false) }
    var editingPdf by remember { mutableStateOf<FarmingPdf?>(null) }

    var showQuizDialog by remember { mutableStateOf(false) }
    var editingQuiz by remember { mutableStateOf<QuizItem?>(null) }

    var showStoryDialog by remember { mutableStateOf(false) }
    var editingStory by remember { mutableStateOf<SuccessStoryItem?>(null) }

    var showUserDialog by remember { mutableStateOf(false) }
    var editingUser by remember { mutableStateOf<Map<String, Any>?>(null) }
    var userToDelete by remember { mutableStateOf<Map<String, Any>?>(null) }

    var userList by remember { mutableStateOf<List<Map<String, Any>>>(emptyList()) }
    var paymentRequestList by remember { mutableStateOf<List<Map<String, Any>>>(emptyList()) }

    fun refreshUsers() {
        FirebaseAuthRepository.fetchAllUsersFromFirestore { list -> userList = list }
    }

    fun refreshPayments() {
        PaymentRequestRepository.fetchPaymentRequests { list -> paymentRequestList = list }
    }

    fun refreshAll() {
        cropList.clear(); cropList.addAll(OfflineFarmingRepository.crops)
        videoList.clear(); videoList.addAll(OfflineFarmingRepository.videos)
        pdfList.clear(); pdfList.addAll(OfflineFarmingRepository.pdfs)
        quizList.clear(); quizList.addAll(OfflineFarmingRepository.quizzes)
        successStoryList.clear(); successStoryList.addAll(OfflineFarmingRepository.successStories)
        refreshUsers()
        refreshPayments()
        OfflineFarmingRepository.fetchCommunityContentFromFirestore {
            quizList.clear(); quizList.addAll(OfflineFarmingRepository.quizzes)
            successStoryList.clear(); successStoryList.addAll(OfflineFarmingRepository.successStories)
        }
    }

    LaunchedEffect(Unit) {
        refreshAll()
    }

    val filteredUsers = remember(userSearchQuery, userList.size) {
        if (userSearchQuery.isBlank()) userList
        else userList.filter {
            val name = it["displayName"]?.toString() ?: ""
            val email = it["email"]?.toString() ?: ""
            name.contains(userSearchQuery, ignoreCase = true) || email.contains(userSearchQuery, ignoreCase = true)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAFCFA))
            .statusBarsPadding()
    ) {
        // Admin Header
        AdminTopHeader(onNavigateBack = onNavigateBack)

        // 5 Modern Admin Tabs
        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = Color.White,
            contentColor = AdminGreen,
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                    color = AdminGreen
                )
            }
        ) {
            Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }) {
                Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Grass, contentDescription = null, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(3.dp))
                    Text("Crops", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                }
            }

            Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }) {
                Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.VideoLibrary, contentDescription = null, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(3.dp))
                    Text("Videos", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                }
            }

            Tab(selected = selectedTab == 2, onClick = { selectedTab = 2 }) {
                Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.PictureAsPdf, contentDescription = null, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(3.dp))
                    Text("PDFs", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                }
            }

            Tab(selected = selectedTab == 3, onClick = { selectedTab = 3 }) {
                Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Group, contentDescription = null, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(3.dp))
                    Text("Users", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                }
            }

            Tab(selected = selectedTab == 4, onClick = { selectedTab = 4 }) {
                Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Receipt, contentDescription = null, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(3.dp))
                    Text("Payments", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                }
            }

            Tab(selected = selectedTab == 5, onClick = { selectedTab = 5 }) {
                Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CloudUpload, contentDescription = null, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(3.dp))
                    Text("Updates", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                }
            }

            Tab(selected = selectedTab == 6, onClick = { selectedTab = 6 }) {
                Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.QuestionAnswer, contentDescription = null, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(3.dp))
                    Text("Quizzes", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                }
            }

            Tab(selected = selectedTab == 7, onClick = { selectedTab = 7 }) {
                Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.EmojiEvents, contentDescription = null, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(3.dp))
                    Text("Stories", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                }
            }
        }

        when (selectedTab) {
            0 -> {
                // Crops Management
                Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("Crop Guides (${cropList.size})", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkText)
                        Button(onClick = { editingCrop = null; showCropDialog = true }, shape = RoundedCornerShape(12.dp), colors = ButtonDefaults.buttonColors(containerColor = AdminGreen)) {
                            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Add Crop", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(cropList) { crop ->
                            AdminCropCard(crop = crop, onEdit = { editingCrop = crop; showCropDialog = true }, onDelete = { cropToDelete = crop })
                        }
                    }
                }
            }
            1 -> {
                // Videos Management
                Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("Video Explanations (${videoList.size})", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkText)
                        Button(onClick = { editingVideo = null; showVideoDialog = true }, shape = RoundedCornerShape(12.dp), colors = ButtonDefaults.buttonColors(containerColor = AdminGreen)) {
                            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Add Video", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(videoList) { video ->
                            AdminVideoCard(
                                video = video,
                                onEdit = { editingVideo = video; showVideoDialog = true },
                                onDelete = {
                                    OfflineFarmingRepository.removeVideo(video.id)
                                    refreshAll()
                                    Toast.makeText(context, "Video removed.", Toast.LENGTH_SHORT).show()
                                }
                            )
                        }
                    }
                }
            }
            2 -> {
                // PDF Manuals Management
                Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("PDF Guides (${pdfList.size})", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkText)
                        Button(onClick = { editingPdf = null; showPdfDialog = true }, shape = RoundedCornerShape(12.dp), colors = ButtonDefaults.buttonColors(containerColor = AdminGreen)) {
                            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Add PDF", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(pdfList) { pdf ->
                            AdminPdfCard(
                                pdf = pdf,
                                onEdit = { editingPdf = pdf; showPdfDialog = true },
                                onDelete = {
                                    OfflineFarmingRepository.removePdf(pdf.id)
                                    refreshAll()
                                    Toast.makeText(context, "PDF manual removed.", Toast.LENGTH_SHORT).show()
                                }
                            )
                        }
                    }
                }
            }
            3 -> {
                // Users CRUD Management
                Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                    OutlinedTextField(
                        value = userSearchQuery,
                        onValueChange = { userSearchQuery = it },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("Search users by name or email...") },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AdminGreen, unfocusedBorderColor = Color(0xFFCBD5E1)),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("User Accounts (${filteredUsers.size})", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkText)
                        Button(
                            onClick = { editingUser = null; showUserDialog = true },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = AdminGreen)
                        ) {
                            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Create User", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    if (filteredUsers.isEmpty()) {
                        Box(modifier = Modifier.fillMaxWidth().padding(30.dp), contentAlignment = Alignment.Center) {
                            Text("No matching user accounts found.", color = MutedText, fontSize = 14.sp)
                        }
                    } else {
                        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            items(filteredUsers) { userMap ->
                                AdminUserCrudCard(
                                    user = userMap,
                                    onEdit = {
                                        editingUser = userMap
                                        showUserDialog = true
                                    },
                                    onDelete = {
                                        userToDelete = userMap
                                    }
                                )
                            }
                        }
                    }
                }
            }
            4 -> {
                // Pending Payments Verification (Agent Code 10150762 Verification)
                Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                    Text("Pending Payment Proofs (${paymentRequestList.size})", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkText)
                    Spacer(modifier = Modifier.height(12.dp))

                    if (paymentRequestList.isEmpty()) {
                        Box(modifier = Modifier.fillMaxWidth().padding(30.dp), contentAlignment = Alignment.Center) {
                            Text("No pending payment proofs submitted yet.", color = MutedText, fontSize = 14.sp)
                        }
                    } else {
                        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            items(paymentRequestList) { req ->
                                AdminPaymentRequestCard(
                                    request = req,
                                    onApprove = { reqId, uid, itemType, itemId ->
                                        PaymentRequestRepository.approvePaymentRequest(reqId, uid, itemType, itemId) { success ->
                                            if (success) {
                                                Toast.makeText(context, "Payment verified & resource unlocked!", Toast.LENGTH_SHORT).show()
                                                refreshPayments()
                                            }
                                        }
                                    },
                                    onReject = { reqId ->
                                        PaymentRequestRepository.rejectPaymentRequest(reqId) { success ->
                                            if (success) {
                                                Toast.makeText(context, "Payment proof rejected.", Toast.LENGTH_SHORT).show()
                                                refreshPayments()
                                            }
                                        }
                                    }
                                )
                            }
                        }
                    }
                }
            }
            5 -> {
                // Compact App Version & Update Publishing
                var newVersionCode by remember { mutableStateOf("2") }
                var newVersionName by remember { mutableStateOf("1.1") }

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Text("🚀 Publish New System Update", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = DarkText)
                            Text("Enter the new version and version name below. All users across the system will instantly be prompted to update.", fontSize = 13.sp, color = MutedText)

                            OutlinedTextField(
                                value = newVersionCode,
                                onValueChange = { newVersionCode = it },
                                label = { Text("Version Code (e.g. 2)") },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true,
                                shape = RoundedCornerShape(12.dp)
                            )

                            OutlinedTextField(
                                value = newVersionName,
                                onValueChange = { newVersionName = it },
                                label = { Text("Version Name (e.g. 1.1)") },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true,
                                shape = RoundedCornerShape(12.dp)
                            )

                            Button(
                                onClick = {
                                    val code = newVersionCode.toIntOrNull() ?: 1
                                    val defaultUrl = "https://raw.githubusercontent.com/mlimi365/Mlimi365/main/website/Mlimi365/Mlimi365.apk"
                                    AppUpdateRepository.publishAppVersion(
                                        versionCode = code,
                                        versionName = newVersionName,
                                        apkUrl = defaultUrl,
                                        releaseNotes = "New update available ($newVersionName). Please update to get the latest features and changes.",
                                        isMandatory = false
                                    ) { success, msg ->
                                        Toast.makeText(context, msg ?: (if (success) "Published!" else "Failed"), Toast.LENGTH_SHORT).show()
                                    }
                                },
                                modifier = Modifier.fillMaxWidth().height(50.dp),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = AdminGreen)
                            ) {
                                Text("Publish Update to All Users", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            }
                        }
                    }
                }
            }
            6 -> {
                // Quizzes Management
                Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("Farming Quizzes (${quizList.size})", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkText)
                        Button(onClick = { editingQuiz = null; showQuizDialog = true }, shape = RoundedCornerShape(12.dp), colors = ButtonDefaults.buttonColors(containerColor = AdminGreen)) {
                            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Add Quiz", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    if (quizList.isEmpty()) {
                        Box(modifier = Modifier.fillMaxWidth().padding(30.dp), contentAlignment = Alignment.Center) {
                            Text("No quizzes posted yet.", color = MutedText, fontSize = 14.sp)
                        }
                    } else {
                        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            items(quizList) { quiz ->
                                AdminQuizCard(
                                    quiz = quiz,
                                    onEdit = { editingQuiz = quiz; showQuizDialog = true },
                                    onDelete = {
                                        OfflineFarmingRepository.removeQuiz(quiz.id)
                                        refreshAll()
                                        Toast.makeText(context, "Quiz removed.", Toast.LENGTH_SHORT).show()
                                    }
                                )
                            }
                        }
                    }
                }
            }
            7 -> {
                // Success Stories Management
                Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("Success Stories (${successStoryList.size})", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkText)
                        Button(onClick = { editingStory = null; showStoryDialog = true }, shape = RoundedCornerShape(12.dp), colors = ButtonDefaults.buttonColors(containerColor = AdminGreen)) {
                            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Add Story", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    if (successStoryList.isEmpty()) {
                        Box(modifier = Modifier.fillMaxWidth().padding(30.dp), contentAlignment = Alignment.Center) {
                            Text("No success stories posted yet.", color = MutedText, fontSize = 14.sp)
                        }
                    } else {
                        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            items(successStoryList) { story ->
                                AdminSuccessStoryCard(
                                    story = story,
                                    onEdit = { editingStory = story; showStoryDialog = true },
                                    onDelete = {
                                        OfflineFarmingRepository.removeSuccessStory(story.id)
                                        refreshAll()
                                        Toast.makeText(context, "Success story removed.", Toast.LENGTH_SHORT).show()
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    // Dialogs
    if (showCropDialog) {
        CropEditorDialog(
            cropToEdit = editingCrop,
            onDismiss = { showCropDialog = false },
            onSave = { updated ->
                OfflineFarmingRepository.addOrUpdateCrop(updated, context)
                refreshAll()
                showCropDialog = false
            }
        )
    }

    if (showQuizDialog) {
        QuizEditorDialog(
            quizToEdit = editingQuiz,
            onDismiss = { showQuizDialog = false },
            onSave = { updated ->
                OfflineFarmingRepository.addOrUpdateQuiz(updated)
                refreshAll()
                showQuizDialog = false
                Toast.makeText(context, "Quiz saved successfully!", Toast.LENGTH_SHORT).show()
            }
        )
    }

    if (showStoryDialog) {
        SuccessStoryEditorDialog(
            storyToEdit = editingStory,
            onDismiss = { showStoryDialog = false },
            onSave = { updated ->
                OfflineFarmingRepository.addOrUpdateSuccessStory(updated)
                refreshAll()
                showStoryDialog = false
                Toast.makeText(context, "Success story saved successfully!", Toast.LENGTH_SHORT).show()
            }
        )
    }

    if (showVideoDialog) {
        VideoEditorDialog(
            videoToEdit = editingVideo,
            onDismiss = { showVideoDialog = false },
            onSave = { updatedVideo ->
                OfflineFarmingRepository.addOrUpdateVideo(updatedVideo)
                refreshAll()
                showVideoDialog = false
                Toast.makeText(context, "Video explanation saved!", Toast.LENGTH_SHORT).show()
            }
        )
    }

    if (showPdfDialog) {
        PdfEditorDialog(
            pdfToEdit = editingPdf,
            onDismiss = { showPdfDialog = false },
            onSave = { updatedPdf ->
                OfflineFarmingRepository.addOrUpdatePdf(updatedPdf)
                refreshAll()
                showPdfDialog = false
                Toast.makeText(context, "PDF manual saved!", Toast.LENGTH_SHORT).show()
            }
        )
    }

    if (showUserDialog) {
        UserEditorDialog(
            userToEdit = editingUser,
            onDismiss = { showUserDialog = false },
            onSave = { name, email, pass, role ->
                val uid = editingUser?.get("uid")?.toString() ?: editingUser?.get("id")?.toString()
                if (uid != null && uid.isNotBlank()) {
                    FirebaseAuthRepository.updateUserByAdmin(uid, name, email, role) { success, msg ->
                        if (success) {
                            Toast.makeText(context, "User details updated!", Toast.LENGTH_SHORT).show()
                            refreshUsers()
                        } else {
                            Toast.makeText(context, msg ?: "Update failed.", Toast.LENGTH_SHORT).show()
                        }
                    }
                } else {
                    FirebaseAuthRepository.createUserByAdmin(email, pass, name, role) { success, msg ->
                        if (success) {
                            Toast.makeText(context, "User account created!", Toast.LENGTH_SHORT).show()
                            refreshUsers()
                        } else {
                            Toast.makeText(context, msg ?: "User creation failed.", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
                showUserDialog = false
            }
        )
    }

    // Confirm Delete User Dialog
    userToDelete?.let { user ->
        val uid = user["uid"]?.toString() ?: user["id"]?.toString() ?: ""
        val name = user["displayName"]?.toString() ?: "User"
        AlertDialog(
            onDismissRequest = { userToDelete = null },
            title = { Text("Delete User Account?") },
            text = { Text("Are you sure you want to permanently delete user '$name'?") },
            confirmButton = {
                Button(
                    onClick = {
                        FirebaseAuthRepository.deleteUserByAdmin(uid) { success ->
                            if (success) {
                                Toast.makeText(context, "User account deleted.", Toast.LENGTH_SHORT).show()
                                refreshUsers()
                            }
                            userToDelete = null
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFDC2626))
                ) { Text("Delete User", color = Color.White) }
            },
            dismissButton = { TextButton(onClick = { userToDelete = null }) { Text("Cancel", color = MutedText) } }
        )
    }

    // Confirm Delete Crop Dialog
    cropToDelete?.let { crop ->
        AlertDialog(
            onDismissRequest = { cropToDelete = null },
            title = { Text("Delete Crop Guide?") },
            text = { Text("Remove '${crop.name}' from the database?") },
            confirmButton = {
                Button(
                    onClick = {
                        OfflineFarmingRepository.removeCrop(crop.id, context)
                        refreshAll()
                        cropToDelete = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFDC2626))
                ) { Text("Delete", color = Color.White) }
            },
            dismissButton = { TextButton(onClick = { cropToDelete = null }) { Text("Cancel", color = MutedText) } }
        )
    }
}

@Composable
private fun AdminTopHeader(onNavigateBack: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onNavigateBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = DarkText)
            }
            Spacer(modifier = Modifier.width(6.dp))
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Admin Portal", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = DarkText)
                    Spacer(modifier = Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .background(Color(0xFFDC2626), RoundedCornerShape(12.dp))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text("SUPER ADMIN", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
                Text("User CRUD, Crops, Videos, PDFs & Payment Verification", fontSize = 12.sp, color = MutedText)
            }
        }
    }
}

@Composable
private fun AdminCropCard(crop: CropGuide, onEdit: () -> Unit, onDelete: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                Box(modifier = Modifier.size(42.dp).background(LightGreen, RoundedCornerShape(10.dp)), contentAlignment = Alignment.Center) {
                    Text(crop.emoji, fontSize = 22.sp)
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(crop.name, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = DarkText)
                    Text("${crop.category} • ${crop.plantingSeason}", fontSize = 12.sp, color = MutedText)
                }
            }
            Row {
                IconButton(onClick = onEdit) { Icon(Icons.Default.Edit, contentDescription = "Edit", tint = AdminGreen) }
                IconButton(onClick = onDelete) { Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color(0xFFDC2626)) }
            }
        }
    }
}

@Composable
private fun AdminVideoCard(video: FarmingVideo, onEdit: () -> Unit, onDelete: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                Box(modifier = Modifier.size(42.dp).background(Color(0xFFFEF3C7), RoundedCornerShape(10.dp)), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.VideoLibrary, contentDescription = null, tint = Color(0xFFD97706))
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(video.title, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkText, maxLines = 1)
                    Text("Tag: ${video.cropTag} • Duration: ${video.duration}", fontSize = 12.sp, color = MutedText)
                }
            }
            Row {
                IconButton(onClick = onEdit) { Icon(Icons.Default.Edit, contentDescription = "Edit", tint = AdminGreen) }
                IconButton(onClick = onDelete) { Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color(0xFFDC2626)) }
            }
        }
    }
}

@Composable
private fun AdminPdfCard(pdf: FarmingPdf, onEdit: () -> Unit, onDelete: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                Box(modifier = Modifier.size(42.dp).background(LightGreen, RoundedCornerShape(10.dp)), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.PictureAsPdf, contentDescription = null, tint = AdminGreen)
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(pdf.title, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkText, maxLines = 1)
                    Text("${pdf.fileSize} • MWK ${pdf.priceMwk.toInt()}", fontSize = 12.sp, color = MutedText)
                }
            }
            Row {
                IconButton(onClick = onEdit) { Icon(Icons.Default.Edit, contentDescription = "Edit", tint = AdminGreen) }
                IconButton(onClick = onDelete) { Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color(0xFFDC2626)) }
            }
        }
    }
}

@Composable
private fun AdminUserCrudCard(
    user: Map<String, Any>,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    val name = user["displayName"]?.toString()?.ifBlank { "Farmer" } ?: "Farmer"
    val email = user["email"]?.toString() ?: "No Email"
    val role = user["role"]?.toString() ?: "user"
    val isAdmin = role.equals("admin", ignoreCase = true)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                Box(
                    modifier = Modifier.size(40.dp).background(if (isAdmin) Color(0xFFFEE2E2) else LightGreen, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (isAdmin) Icons.Default.AdminPanelSettings else Icons.Default.Person,
                        contentDescription = null,
                        tint = if (isAdmin) Color(0xFFDC2626) else AdminGreen
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(name, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkText)
                        Spacer(modifier = Modifier.width(6.dp))
                        Box(
                            modifier = Modifier
                                .background(if (isAdmin) Color(0xFFFEE2E2) else LightGreen, RoundedCornerShape(6.dp))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = if (isAdmin) "ADMIN" else "REGULAR USER",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isAdmin) Color(0xFFDC2626) else AdminGreen
                            )
                        }
                    }
                    Text(email, fontSize = 11.sp, color = MutedText)
                }
            }

            Row {
                IconButton(onClick = onEdit) { Icon(Icons.Default.Edit, contentDescription = "Edit User", tint = AdminGreen) }
                IconButton(onClick = onDelete) { Icon(Icons.Default.Delete, contentDescription = "Delete User", tint = Color(0xFFDC2626)) }
            }
        }
    }
}

@Composable
private fun AdminPaymentRequestCard(
    request: Map<String, Any>,
    onApprove: (String, String, String, String) -> Unit,
    onReject: (String) -> Unit
) {
    val reqId = request["id"]?.toString() ?: ""
    val email = request["userEmail"]?.toString() ?: "Unknown User"
    val uid = request["userUid"]?.toString() ?: ""
    val amount = request["amount"]?.toString()?.toDoubleOrNull() ?: 0.0
    val itemType = request["itemType"]?.toString() ?: "subscription"
    val itemId = request["itemId"]?.toString() ?: ""
    val phone = request["phone"]?.toString() ?: ""
    val txRef = request["transactionRef"]?.toString() ?: ""
    val status = request["status"]?.toString() ?: "pending"

    val isPending = status.equals("pending", ignoreCase = true)
    val isApproved = status.equals("approved", ignoreCase = true)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, if (isPending) Color(0xFFF59E0B) else Color(0xFFE2E8F0))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(email, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkText)
                Box(
                    modifier = Modifier
                        .background(
                            color = when {
                                isApproved -> Color(0xFFD1FAE5)
                                isPending -> Color(0xFFFEF3C7)
                                else -> Color(0xFFFEE2E2)
                            },
                            shape = RoundedCornerShape(6.dp)
                        )
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = status.uppercase(),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = when {
                            isApproved -> Color(0xFF065F46)
                            isPending -> Color(0xFF92400E)
                            else -> Color(0xFFDC2626)
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))
            Text("Type: ${itemType.uppercase()} • Amount: MWK ${amount.toInt()}", fontSize = 12.sp, color = DarkText, fontWeight = FontWeight.SemiBold)
            Text("Phone: $phone • Ref/Receipt: $txRef", fontSize = 12.sp, color = MutedText)

            if (isPending) {
                Spacer(modifier = Modifier.height(10.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = { onApprove(reqId, uid, itemType, itemId) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = AdminGreen)
                    ) {
                        Text("Approve & Unlock", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }

                    OutlinedButton(
                        onClick = { onReject(reqId) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.5.dp, Color(0xFFDC2626)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFDC2626))
                    ) {
                        Text("Reject", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun UserEditorDialog(
    userToEdit: Map<String, Any>?,
    onDismiss: () -> Unit,
    onSave: (name: String, email: String, password: String, role: String) -> Unit
) {
    var name by remember { mutableStateOf(userToEdit?.get("displayName")?.toString() ?: "") }
    var email by remember { mutableStateOf(userToEdit?.get("email")?.toString() ?: "") }
    var password by remember { mutableStateOf("") }
    var selectedRole by remember { mutableStateOf(userToEdit?.get("role")?.toString() ?: "user") }

    val isEditing = userToEdit != null

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (isEditing) "Edit User Account" else "Create New User", fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Full Name") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email Address") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                if (!isEditing) {
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Password (At least 6 chars)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                }

                Text("User Role:", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = DarkText)

                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = selectedRole.equals("user", ignoreCase = true),
                        onClick = { selectedRole = "user" },
                        colors = RadioButtonDefaults.colors(selectedColor = AdminGreen)
                    )
                    Text("Regular User (Farmer)", fontSize = 13.sp, color = DarkText)
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = selectedRole.equals("admin", ignoreCase = true),
                        onClick = { selectedRole = "admin" },
                        colors = RadioButtonDefaults.colors(selectedColor = Color(0xFFDC2626))
                    )
                    Text("Admin User", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFFDC2626))
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (email.isBlank()) return@Button
                    onSave(name.trim(), email.trim(), password.trim(), selectedRole)
                },
                colors = ButtonDefaults.buttonColors(containerColor = AdminGreen)
            ) {
                Text(if (isEditing) "Save User" else "Create User", color = Color.White, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel", color = MutedText) }
        }
    )
}

@Composable
private fun CropEditorDialog(cropToEdit: CropGuide?, onDismiss: () -> Unit, onSave: (CropGuide) -> Unit) {
    var name by remember { mutableStateOf(cropToEdit?.name ?: "") }
    var emoji by remember { mutableStateOf(cropToEdit?.emoji ?: "🌱") }
    var category by remember { mutableStateOf(cropToEdit?.category ?: "Cereals") }
    var season by remember { mutableStateOf(cropToEdit?.plantingSeason ?: "Rainy Season") }
    var plantingGuide by remember { mutableStateOf(cropToEdit?.plantingGuide ?: "") }
    var spacing by remember { mutableStateOf(cropToEdit?.spacing ?: "") }
    var fertilizer by remember { mutableStateOf(cropToEdit?.fertilizer ?: "") }
    var weeding by remember { mutableStateOf(cropToEdit?.weeding ?: "") }
    var harvesting by remember { mutableStateOf(cropToEdit?.harvesting ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (cropToEdit != null) "Edit Crop Guide" else "Add Crop Guide", fontWeight = FontWeight.Bold) },
        text = {
            Column(modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = emoji, onValueChange = { emoji = it }, label = { Text("Emoji") }, modifier = Modifier.width(70.dp))
                    OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") }, modifier = Modifier.weight(1f))
                }
                OutlinedTextField(value = category, onValueChange = { category = it }, label = { Text("Category") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = season, onValueChange = { season = it }, label = { Text("Planting Season") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = plantingGuide, onValueChange = { plantingGuide = it }, label = { Text("Planting Guide") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = spacing, onValueChange = { spacing = it }, label = { Text("Spacing") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = fertilizer, onValueChange = { fertilizer = it }, label = { Text("Fertilizer") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = weeding, onValueChange = { weeding = it }, label = { Text("Weeding") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = harvesting, onValueChange = { harvesting = it }, label = { Text("Harvesting") }, modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = {
            Button(onClick = {
                if (name.isBlank()) return@Button
                val id = cropToEdit?.id ?: name.lowercase().replace(" ", "_")
                onSave(CropGuide(id, name.trim(), emoji, category, season, plantingGuide, spacing, fertilizer, weeding, harvesting))
            }, colors = ButtonDefaults.buttonColors(containerColor = AdminGreen)) { Text("Save", color = Color.White) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

@Composable
private fun VideoEditorDialog(videoToEdit: FarmingVideo?, onDismiss: () -> Unit, onSave: (FarmingVideo) -> Unit) {
    var title by remember { mutableStateOf(videoToEdit?.title ?: "") }
    var desc by remember { mutableStateOf(videoToEdit?.description ?: "") }
    var url by remember { mutableStateOf(videoToEdit?.videoUrl ?: "") }
    var duration by remember { mutableStateOf(videoToEdit?.duration ?: "08:00") }
    var cropTag by remember { mutableStateOf(videoToEdit?.cropTag ?: "Maize") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (videoToEdit != null) "Edit Video Explanation" else "Add Video Explanation", fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Video Title") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = desc, onValueChange = { desc = it }, label = { Text("Description") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = url, onValueChange = { url = it }, label = { Text("Video URL (YouTube / MP4)") }, modifier = Modifier.fillMaxWidth())
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = cropTag, onValueChange = { cropTag = it }, label = { Text("Crop Tag") }, modifier = Modifier.weight(1f))
                    OutlinedTextField(value = duration, onValueChange = { duration = it }, label = { Text("Duration") }, modifier = Modifier.width(100.dp))
                }
            }
        },
        confirmButton = {
            Button(onClick = {
                if (title.isBlank()) return@Button
                val id = videoToEdit?.id ?: "v_${System.currentTimeMillis()}"
                onSave(FarmingVideo(id, title.trim(), desc, url.trim(), duration, cropTag, true))
            }, colors = ButtonDefaults.buttonColors(containerColor = AdminGreen)) { Text("Save Video", color = Color.White) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

@Composable
private fun PdfEditorDialog(pdfToEdit: FarmingPdf?, onDismiss: () -> Unit, onSave: (FarmingPdf) -> Unit) {
    var title by remember { mutableStateOf(pdfToEdit?.title ?: "") }
    var desc by remember { mutableStateOf(pdfToEdit?.description ?: "") }
    var url by remember { mutableStateOf(pdfToEdit?.pdfUrl ?: "") }
    var size by remember { mutableStateOf(pdfToEdit?.fileSize ?: "2.5 MB") }
    var category by remember { mutableStateOf(pdfToEdit?.category ?: "Cereals") }
    var priceMwk by remember { mutableStateOf((pdfToEdit?.priceMwk ?: 2000.0).toInt().toString()) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (pdfToEdit != null) "Edit PDF Manual" else "Add PDF Manual", fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Manual Title") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = desc, onValueChange = { desc = it }, label = { Text("Description") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = url, onValueChange = { url = it }, label = { Text("PDF Download URL") }, modifier = Modifier.fillMaxWidth())
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = category, onValueChange = { category = it }, label = { Text("Category") }, modifier = Modifier.weight(1f))
                    OutlinedTextField(value = size, onValueChange = { size = it }, label = { Text("File Size") }, modifier = Modifier.width(100.dp))
                }
                OutlinedTextField(value = priceMwk, onValueChange = { priceMwk = it }, label = { Text("Price (MWK)") }, modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = {
            Button(onClick = {
                if (title.isBlank()) return@Button
                val id = pdfToEdit?.id ?: "pdf_${System.currentTimeMillis()}"
                val price = priceMwk.toDoubleOrNull() ?: 2000.0
                onSave(FarmingPdf(id, title.trim(), desc, url.trim(), size, price, category))
            }, colors = ButtonDefaults.buttonColors(containerColor = AdminGreen)) { Text("Save PDF", color = Color.White) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

@Composable
private fun QuizEditorDialog(
    quizToEdit: QuizItem?,
    onDismiss: () -> Unit,
    onSave: (QuizItem) -> Unit
) {
    var question by remember { mutableStateOf(quizToEdit?.question ?: "") }
    var optA by remember { mutableStateOf(quizToEdit?.optionA ?: "") }
    var optB by remember { mutableStateOf(quizToEdit?.optionB ?: "") }
    var optC by remember { mutableStateOf(quizToEdit?.optionC ?: "") }
    var optD by remember { mutableStateOf(quizToEdit?.optionD ?: "") }
    var correctIndexStr by remember { mutableStateOf(quizToEdit?.correctAnswerIndex?.toString() ?: "0") }
    var explanation by remember { mutableStateOf(quizToEdit?.explanation ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (quizToEdit == null) "Add Quiz" else "Edit Quiz", fontWeight = FontWeight.Bold) },
        text = {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(value = question, onValueChange = { question = it }, label = { Text("Question") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp))
                OutlinedTextField(value = optA, onValueChange = { optA = it }, label = { Text("Option A") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp))
                OutlinedTextField(value = optB, onValueChange = { optB = it }, label = { Text("Option B") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp))
                OutlinedTextField(value = optC, onValueChange = { optC = it }, label = { Text("Option C") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp))
                OutlinedTextField(value = optD, onValueChange = { optD = it }, label = { Text("Option D") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp))
                OutlinedTextField(value = correctIndexStr, onValueChange = { correctIndexStr = it }, label = { Text("Correct Answer Index (0=A, 1=B, 2=C, 3=D)") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp))
                OutlinedTextField(value = explanation, onValueChange = { explanation = it }, label = { Text("Explanation") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp))
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val id = quizToEdit?.id ?: "quiz_${System.currentTimeMillis()}"
                    val cIdx = correctIndexStr.toIntOrNull() ?: 0
                    onSave(QuizItem(id, question, optA, optB, optC, optD, cIdx, explanation))
                },
                colors = ButtonDefaults.buttonColors(containerColor = AdminGreen)
            ) {
                Text("Save Quiz", color = Color.White)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Composable
private fun SuccessStoryEditorDialog(
    storyToEdit: SuccessStoryItem?,
    onDismiss: () -> Unit,
    onSave: (SuccessStoryItem) -> Unit
) {
    var farmerName by remember { mutableStateOf(storyToEdit?.farmerName ?: "") }
    var location by remember { mutableStateOf(storyToEdit?.location ?: "") }
    var storyText by remember { mutableStateOf(storyToEdit?.storyText ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (storyToEdit == null) "Add Success Story" else "Edit Success Story", fontWeight = FontWeight.Bold) },
        text = {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(value = farmerName, onValueChange = { farmerName = it }, label = { Text("Farmer Name") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp))
                OutlinedTextField(value = location, onValueChange = { location = it }, label = { Text("Location / District") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp))
                OutlinedTextField(value = storyText, onValueChange = { storyText = it }, label = { Text("Success Story Content") }, modifier = Modifier.fillMaxWidth(), minLines = 4, shape = RoundedCornerShape(10.dp))
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val id = storyToEdit?.id ?: "story_${System.currentTimeMillis()}"
                    onSave(SuccessStoryItem(id, farmerName, location, storyText, storyToEdit?.timestamp ?: System.currentTimeMillis()))
                },
                colors = ButtonDefaults.buttonColors(containerColor = AdminGreen)
            ) {
                Text("Save Story", color = Color.White)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Composable
private fun AdminQuizCard(quiz: QuizItem, onEdit: () -> Unit, onDelete: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(text = "❓ ${quiz.question}", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = DarkText)
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = "A) ${quiz.optionA}\nB) ${quiz.optionB}\nC) ${quiz.optionC}\nD) ${quiz.optionD}", fontSize = 13.sp, color = MutedText)
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                IconButton(onClick = onEdit) { Icon(Icons.Default.Edit, contentDescription = null, tint = AdminGreen) }
                IconButton(onClick = onDelete) { Icon(Icons.Default.Delete, contentDescription = null, tint = Color.Red) }
            }
        }
    }
}

@Composable
private fun AdminSuccessStoryCard(story: SuccessStoryItem, onEdit: () -> Unit, onDelete: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(text = "🌟 ${story.farmerName} (${story.location})", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = DarkText)
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = story.storyText, fontSize = 13.sp, color = MutedText)
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                IconButton(onClick = onEdit) { Icon(Icons.Default.Edit, contentDescription = null, tint = AdminGreen) }
                IconButton(onClick = onDelete) { Icon(Icons.Default.Delete, contentDescription = null, tint = Color.Red) }
            }
        }
    }
}
