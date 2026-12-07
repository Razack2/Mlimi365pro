package com.example.mlimi365.model

import com.example.mlimi365.ui.screens.ReminderItem
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions

object FirebaseReminderRepository {

    private val db by lazy {
        try {
            FirebaseFirestore.getInstance()
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    private const val COLLECTION_REMINDERS = "reminders"
    private const val COLLECTION_CROPS = "crops"
    private const val COLLECTION_VIDEOS = "videos"
    private const val COLLECTION_PDFS = "pdfs"
    private const val COLLECTION_MONTHS = "calendar_months"

    fun syncReminderToRemote(reminder: ReminderItem) {
        val firestore = db ?: return
        val reminderData = mapOf(
            "id" to reminder.id,
            "title" to reminder.title,
            "dateText" to reminder.dateText,
            "isCompleted" to reminder.isCompleted,
            "relatedCrop" to reminder.relatedCrop,
            "timestampMillis" to reminder.timestampMillis,
            "updatedAt" to System.currentTimeMillis()
        )

        firestore.collection(COLLECTION_REMINDERS)
            .document(reminder.id)
            .set(reminderData, SetOptions.merge())
            .addOnFailureListener { e ->
                e.printStackTrace()
            }
    }

    fun syncAllRemindersToRemote(reminders: List<ReminderItem>) {
        reminders.forEach { syncReminderToRemote(it) }
    }

    fun deleteReminderFromRemote(reminderId: String) {
        val firestore = db ?: return
        firestore.collection(COLLECTION_REMINDERS)
            .document(reminderId)
            .delete()
            .addOnFailureListener { e ->
                e.printStackTrace()
            }
    }

    fun syncCropToRemote(crop: CropGuide) {
        val firestore = db ?: return
        val cropData = mapOf(
            "id" to crop.id,
            "name" to crop.name,
            "emoji" to crop.emoji,
            "category" to crop.category,
            "plantingSeason" to crop.plantingSeason,
            "plantingGuide" to crop.plantingGuide,
            "spacing" to crop.spacing,
            "fertilizer" to crop.fertilizer,
            "weeding" to crop.weeding,
            "harvesting" to crop.harvesting,
            "nameNy" to crop.nameNy,
            "categoryNy" to crop.categoryNy,
            "plantingSeasonNy" to crop.plantingSeasonNy,
            "plantingGuideNy" to crop.plantingGuideNy,
            "spacingNy" to crop.spacingNy,
            "fertilizerNy" to crop.fertilizerNy,
            "weedingNy" to crop.weedingNy,
            "harvestingNy" to crop.harvestingNy,
            "updatedAt" to System.currentTimeMillis()
        )
        firestore.collection(COLLECTION_CROPS)
            .document(crop.id)
            .set(cropData, SetOptions.merge())
    }

    fun deleteCropFromRemote(cropId: String) {
        val firestore = db ?: return
        firestore.collection(COLLECTION_CROPS).document(cropId).delete()
    }

    fun syncAllCropsToRemote() {
        OfflineFarmingRepository.crops.forEach { syncCropToRemote(it) }
    }

    fun syncVideoToRemote(video: FarmingVideo) {
        val firestore = db ?: return
        val videoData = mapOf(
            "id" to video.id,
            "title" to video.title,
            "description" to video.description,
            "videoUrl" to video.videoUrl,
            "duration" to video.duration,
            "cropTag" to video.cropTag,
            "isPremium" to video.isPremium,
            "titleNy" to video.titleNy,
            "descriptionNy" to video.descriptionNy,
            "updatedAt" to System.currentTimeMillis()
        )
        firestore.collection(COLLECTION_VIDEOS)
            .document(video.id)
            .set(videoData, SetOptions.merge())
    }

    fun deleteVideoFromRemote(videoId: String) {
        val firestore = db ?: return
        firestore.collection(COLLECTION_VIDEOS).document(videoId).delete()
    }

    fun fetchVideosFromRemote(onResult: (List<FarmingVideo>) -> Unit) {
        val firestore = db ?: run { onResult(emptyList()); return }
        firestore.collection(COLLECTION_VIDEOS)
            .get()
            .addOnSuccessListener { snapshot ->
                val list = snapshot.documents.mapNotNull { doc ->
                    val id = doc.getString("id") ?: doc.id
                    val title = doc.getString("title") ?: return@mapNotNull null
                    val desc = doc.getString("description") ?: ""
                    val url = doc.getString("videoUrl") ?: ""
                    val duration = doc.getString("duration") ?: "08:00"
                    val cropTag = doc.getString("cropTag") ?: "General"
                    val isPremium = doc.getBoolean("isPremium") ?: true
                    val titleNy = doc.getString("titleNy") ?: ""
                    val descNy = doc.getString("descriptionNy") ?: ""

                    FarmingVideo(id, title, desc, url, duration, cropTag, isPremium, titleNy, descNy)
                }
                onResult(list)
            }
            .addOnFailureListener {
                onResult(emptyList())
            }
    }

    fun syncAllVideosToRemote() {
        OfflineFarmingRepository.videos.forEach { syncVideoToRemote(it) }
    }

    fun syncPdfToRemote(pdf: FarmingPdf) {
        val firestore = db ?: return
        val pdfData = mapOf(
            "id" to pdf.id,
            "title" to pdf.title,
            "description" to pdf.description,
            "pdfUrl" to pdf.pdfUrl,
            "fileSize" to pdf.fileSize,
            "priceMwk" to pdf.priceMwk,
            "category" to pdf.category,
            "titleNy" to pdf.titleNy,
            "descriptionNy" to pdf.descriptionNy,
            "updatedAt" to System.currentTimeMillis()
        )
        firestore.collection(COLLECTION_PDFS)
            .document(pdf.id)
            .set(pdfData, SetOptions.merge())
    }

    fun deletePdfFromRemote(pdfId: String) {
        val firestore = db ?: return
        firestore.collection(COLLECTION_PDFS).document(pdfId).delete()
    }

    fun fetchPdfsFromRemote(onResult: (List<FarmingPdf>) -> Unit) {
        val firestore = db ?: run { onResult(emptyList()); return }
        firestore.collection(COLLECTION_PDFS)
            .get()
            .addOnSuccessListener { snapshot ->
                val list = snapshot.documents.mapNotNull { doc ->
                    val id = doc.getString("id") ?: doc.id
                    val title = doc.getString("title") ?: return@mapNotNull null
                    val desc = doc.getString("description") ?: ""
                    val url = doc.getString("pdfUrl") ?: ""
                    val fileSize = doc.getString("fileSize") ?: "2.0 MB"
                    val priceMwk = doc.getDouble("priceMwk") ?: 2000.0
                    val category = doc.getString("category") ?: "General"
                    val titleNy = doc.getString("titleNy") ?: ""
                    val descNy = doc.getString("descriptionNy") ?: ""

                    FarmingPdf(id, title, desc, url, fileSize, priceMwk, category, titleNy, descNy)
                }
                onResult(list)
            }
            .addOnFailureListener {
                onResult(emptyList())
            }
    }

    fun syncAllPdfsToRemote() {
        OfflineFarmingRepository.pdfs.forEach { syncPdfToRemote(it) }
    }

    fun syncAllMonthsToRemote() {
        val firestore = db ?: return
        OfflineFarmingRepository.calendarMonths.forEach { month ->
            val monthData = mapOf(
                "monthNumber" to month.monthNumber,
                "monthName" to month.monthName,
                "periodTitle" to month.periodTitle,
                "seasonType" to month.seasonType,
                "description" to month.description,
                "activities" to month.activities,
                "suitableCrops" to month.suitableCrops,
                "monthNameNy" to month.monthNameNy,
                "periodTitleNy" to month.periodTitleNy,
                "seasonTypeNy" to month.seasonTypeNy,
                "descriptionNy" to month.descriptionNy,
                "activitiesNy" to month.activitiesNy
            )
            firestore.collection(COLLECTION_MONTHS)
                .document(month.monthNumber.toString())
                .set(monthData, SetOptions.merge())
        }
    }
}
