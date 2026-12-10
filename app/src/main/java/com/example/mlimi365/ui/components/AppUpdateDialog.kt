package com.example.mlimi365.ui.components

import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.FileProvider
import com.example.mlimi365.model.AppUpdateRepository
import com.example.mlimi365.model.AppVersionInfo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.net.HttpURLConnection
import java.net.URL

@Composable
fun AppUpdateDialog() {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    var latestVersion by remember { mutableStateOf<AppVersionInfo?>(null) }
    var showDialog by remember { mutableStateOf(false) }
    var isDownloading by remember { mutableStateOf(false) }

    val currentVersionCode = remember { AppUpdateRepository.getCurrentAppVersionCode(context) }

    DisposableEffect(Unit) {
        AppUpdateRepository.observeLatestVersion { remote ->
            if (remote.versionCode > currentVersionCode) {
                latestVersion = remote
                showDialog = true
            }
        }
        onDispose {}
    }

    if (showDialog && latestVersion != null) {
        val info = latestVersion!!

        AlertDialog(
            onDismissRequest = {
                if (!info.isMandatory) {
                    showDialog = false
                }
            },
            title = {
                Text(
                    text = "🚀 System Update Available (${info.versionName})",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column {
                    Text(text = "A new system-wide update for Mlimi365 has been published by the admin.")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "What's New:\n${info.releaseNotes}",
                        fontSize = 14.sp
                    )
                    if (isDownloading) {
                        Spacer(modifier = Modifier.height(16.dp))
                        LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = "Downloading update APK...", fontSize = 12.sp)
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val rawUrl = info.apkUrl.trim()
                        val apkUrl = if (rawUrl.isEmpty() || !rawUrl.startsWith("http", ignoreCase = true)) {
                            "https://raw.githubusercontent.com/mlimi365/Mlimi365/main/website/Mlimi365/Mlimi365.apk"
                        } else {
                            rawUrl
                        }

                        isDownloading = true
                        coroutineScope.launch {
                            val downloadedFile = downloadApkFile(context, apkUrl)
                            isDownloading = false
                            if (downloadedFile != null && downloadedFile.exists()) {
                                installApk(context, downloadedFile)
                            } else {
                                Toast.makeText(context, "Failed to download update APK.", Toast.LENGTH_LONG).show()
                            }
                        }
                    },
                    enabled = !isDownloading
                ) {
                    Text(text = if (isDownloading) "Downloading..." else "Update Now")
                }
            },
            dismissButton = {
                if (!info.isMandatory) {
                    OutlinedButton(
                        onClick = { showDialog = false },
                        enabled = !isDownloading
                    ) {
                        Text(text = "Later")
                    }
                }
            }
        )
    }
}

private suspend fun downloadApkFile(context: Context, urlString: String): File? = withContext(Dispatchers.IO) {
    try {
        val url = URL(urlString)
        val connection = url.openConnection() as HttpURLConnection
        connection.connectTimeout = 15000
        connection.readTimeout = 15000
        connection.connect()

        if (connection.responseCode != HttpURLConnection.HTTP_OK) {
            return@withContext null
        }

        val file = File(context.cacheDir, "Mlimi365_update.apk")
        if (file.exists()) {
            file.delete()
        }

        connection.inputStream.use { input ->
            file.outputStream().use { output ->
                input.copyTo(output)
            }
        }
        file
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}

private fun installApk(context: Context, file: File) {
    try {
        val apkUri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(apkUri, "application/vnd.android.package-archive")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    } catch (e: Exception) {
        e.printStackTrace()
        Toast.makeText(context, "Failed to install APK: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
    }
}
