package com.example.mlimi365.model

import android.content.Context
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

data class AppVersionInfo(
    val versionCode: Int = 1,
    val versionName: String = "1.0",
    val apkUrl: String = "",
    val releaseNotes: String = "Bug fixes and performance improvements.",
    val isMandatory: Boolean = false
)

object AppUpdateRepository {
    private val firestore by lazy { FirebaseFirestore.getInstance() }

    suspend fun fetchLatestVersion(): AppVersionInfo? {
        return try {
            val snapshot = firestore.collection("settings").document("app_version").get().await()
            if (snapshot.exists()) {
                AppVersionInfo(
                    versionCode = (snapshot.getLong("versionCode") ?: 1).toInt(),
                    versionName = snapshot.getString("versionName") ?: "1.0",
                    apkUrl = snapshot.getString("apkUrl") ?: "",
                    releaseNotes = snapshot.getString("releaseNotes") ?: "New update available.",
                    isMandatory = snapshot.getBoolean("isMandatory") ?: false
                )
            } else {
                null
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    fun observeLatestVersion(onUpdate: (AppVersionInfo) -> Unit) {
        firestore.collection("settings").document("app_version")
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null && snapshot.exists()) {
                    val info = AppVersionInfo(
                        versionCode = (snapshot.getLong("versionCode") ?: 1).toInt(),
                        versionName = snapshot.getString("versionName") ?: "1.0",
                        apkUrl = snapshot.getString("apkUrl") ?: "",
                        releaseNotes = snapshot.getString("releaseNotes") ?: "New update available.",
                        isMandatory = snapshot.getBoolean("isMandatory") ?: false
                    )
                    onUpdate(info)
                }
            }
    }

    fun publishAppVersion(
        versionCode: Int,
        versionName: String,
        apkUrl: String,
        releaseNotes: String,
        isMandatory: Boolean,
        onResult: (Boolean, String?) -> Unit
    ) {
        val data = mapOf(
            "versionCode" to versionCode,
            "versionName" to versionName,
            "apkUrl" to apkUrl,
            "releaseNotes" to releaseNotes,
            "isMandatory" to isMandatory,
            "updatedAt" to System.currentTimeMillis()
        )
        firestore.collection("settings").document("app_version")
            .set(data)
            .addOnSuccessListener {
                onResult(true, "System-wide update broadcasted successfully to all users!")
            }
            .addOnFailureListener { e ->
                onResult(false, e.localizedMessage ?: "Failed to publish system update.")
            }
    }

    fun getCurrentAppVersionCode(context: Context): Int {
        return try {
            val pInfo = context.packageManager.getPackageInfo(context.packageName, 0)
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.P) {
                pInfo.longVersionCode.toInt()
            } else {
                @Suppress("DEPRECATION")
                pInfo.versionCode
            }
        } catch (e: Exception) {
            1
        }
    }

    fun getCurrentAppVersionName(context: Context): String {
        return try {
            val pInfo = context.packageManager.getPackageInfo(context.packageName, 0)
            pInfo.versionName ?: "1.0"
        } catch (e: Exception) {
            "1.0"
        }
    }
}
