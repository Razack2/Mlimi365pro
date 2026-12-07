# Mlimi365 - Farm Season & Crop Guide

Mlimi365 is an Android application designed to empower small-scale farmers in Malawi with accessible, offline-first agricultural knowledge. It provides a comprehensive January-to-December farming calendar, crop-specific growing guides, crop-linked seasonal activity reminders, and multi-language support (English & Chichewa) to help farmers make better decisions and achieve healthier harvests.

## Tech Stack
- **Language:** Kotlin
- **UI Framework:** Jetpack Compose (Material 3)
- **Minimum SDK:** API 24 (Android 7.0) | **Target SDK:** API 37
- **Database:** Room SQLite (Offline persistence)
- **Background Work:** WorkManager & AlarmManager
- **Backend & Auth:** Firebase Auth & Cloud Firestore (Cloud Sync)
- **Architecture:** MVVM (Model-View-ViewModel)

## 5. Functional Requirements Compliance
The application shall:
1. **[x] Display a January to December farming calendar showing important farming periods.** (`CalendarScreen.kt`)
2. **[x] Identify the current farming period based on the current date.** (`HomeScreen.kt` & `CalendarScreen.kt`)
3. **[x] Display crops suitable for the current farming period.** (`HomeScreen.kt` & `FarmingData.kt`)
4. **[x] Allow farmers to select a crop and view its basic growing guide.** (`CropDetailScreen.kt`)
5. **[x] Provide basic crop-growing guidance on planting, spacing, fertilizer, weeding, and harvesting.** (`CropDetailScreen.kt`)
6. **[x] Provide reminders for important seasonal farming activities with exact AlarmManager notifications.** (`RemindersScreen.kt` & `ReminderScheduler.kt`)
7. **[x] Allow farmers to search for crops and access their growing information.** (`SearchScreen.kt`)
8. **[x] Provide the main farming information offline, allowing farmers to use the application without continuous internet connectivity.** (`OfflineFarmingRepository.kt` & `MlimiDatabase.kt`)

## 6. Non-Functional Requirements Compliance
- **Usability:** Simple, clean Jetpack Compose interface with bottom navigation, crop-linked reminder shortcuts, and language toggle (English & Chichewa).
- **Performance:** Instant offline information retrieval (under 1 second).
- **Availability:** 100% offline functionality for farming calendar, crop guides, search, and reminder alarms.
- **Reliability:** Validated agricultural recommendations adapted from official guidelines published by the Ministry of Agriculture, Irrigation and Water Development (Malawi) & Department of Agricultural Extension Services (DAES).
- **Compatibility:** Fully tested and compatible across modern Android smartphones and screen sizes.

## UI & Feature Implementation Status
- [x] Splash Screen
- [x] Onboarding Screen
- [x] Authentication (Login / Register / User Account Profile)
- [x] Home Screen (Current Period & Recommended Crops)
- [x] Farming Calendar Screen (Jan - Dec Periods)
- [x] Crop Details Screen (Planting, Spacing, Fertilizer, Weeding, Harvesting)
- [x] Search Screen (Offline Filter & Search)
- [x] Reminders & Notifications (Exact AlarmManager & Crop-Linked Shortcuts)
- [x] Multi-Language Support (English & Chichewa / Chinyanja)
- [x] Agricultural Data Citation Footers & Disclaimers
