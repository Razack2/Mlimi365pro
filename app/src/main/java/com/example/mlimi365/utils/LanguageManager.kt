package com.example.mlimi365.utils

import android.content.Context

object LanguageManager {
    private const val PREFS_NAME = "mlimi365_lang_prefs"
    private const val KEY_LANG = "selected_language"

    fun getLanguage(context: Context): String {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_LANG, "en") ?: "en"
    }

    fun setLanguage(context: Context, langCode: String) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_LANG, langCode).apply()
    }

    fun isChichewa(context: Context): Boolean {
        return getLanguage(context) == "ny"
    }

    // Navigation Labels
    fun getHomeNavLabel(context: Context): String = if (isChichewa(context)) "Pakhomo" else "Home"
    fun getCalendarNavLabel(context: Context): String = if (isChichewa(context)) "Kalendala" else "Calendar"
    fun getSearchNavLabel(context: Context): String = if (isChichewa(context)) "Fufuzani" else "Search"
    fun getRemindersNavLabel(context: Context): String = if (isChichewa(context)) "Zikumbutso" else "Reminders"

    // Home Screen Strings
    fun getGreetingMorning(context: Context): String = if (isChichewa(context)) "Moni wa m'mawa," else "Good morning,"
    fun getGreetingAfternoon(context: Context): String = if (isChichewa(context)) "Moni wa masana," else "Good afternoon,"
    fun getGreetingEvening(context: Context): String = if (isChichewa(context)) "Moni wa madzulo," else "Good evening,"
    fun getGreetingNight(context: Context): String = if (isChichewa(context)) "Usiku wabwino," else "Good night,"
    fun getGreetingFarmerFallback(context: Context): String = if (isChichewa(context)) "Mlimi" else "Farmer"

    fun getCurrentPeriodLabel(context: Context): String = if (isChichewa(context)) "NTHAWI YAYINO" else "CURRENT PERIOD"
    fun getRecommendedCropsTitle(context: Context): String = if (isChichewa(context)) "Mbewu Zoyenera" else "Recommended Crops"
    fun getViewAllLabel(context: Context): String = if (isChichewa(context)) "Ona Zonse" else "View All"
    fun getViewCropGuidesButton(context: Context): String = if (isChichewa(context)) "Ona Zitsogozo za Mbewu" else "View Crop Guides"

    fun getTodaysReminderTitle(context: Context): String = if (isChichewa(context)) "Chikumbutso Cha Lero" else "Today's Reminder"
    fun getTodaysReminderBody(context: Context): String = if (isChichewa(context)) "Konzani munda ndikukonzekera kudzala." else "Prepare land for planting."
    fun getTapToViewDetails(context: Context): String = if (isChichewa(context)) "Kukhudza kuti muwone zambiri" else "Tap to view details"

    // Calendar Screen Strings
    fun getFarmingCalendarTitle(context: Context): String = if (isChichewa(context)) "Kalendala ya Zaulimi" else "Farming Calendar"
    fun getFarmingCalendarSubtitle(context: Context): String = if (isChichewa(context)) "Chitsogozo cha chaka chonse cha zaulimi (Ili pafoni)" else "January to December seasonal guide (Offline)"
    fun getCurrentMonthBadge(context: Context): String = if (isChichewa(context)) "Mwezi Uno" else "Current Month"
    fun getKeyActivitiesTitle(context: Context): String = if (isChichewa(context)) "Zoyenera Kuchita:" else "Key Activities:"

    // Search Screen Strings
    fun getSearchHeaderTitle(context: Context): String = if (isChichewa(context)) "Fufuzani Mbewu" else "Search Crops"
    fun getSearchPlaceholder(context: Context): String = if (isChichewa(context)) "Fufuzani dzina la mbewu..." else "Search for a crop..."
    fun getPopularSearchesTitle(context: Context): String = if (isChichewa(context)) "Zofufuzidwa Kwambiri" else "Popular Searches"
    fun getRecentTitle(context: Context): String = if (isChichewa(context)) "Zaposachedwa" else "Recent"
    fun getAllCropsTitle(context: Context): String = if (isChichewa(context)) "Mbewu Zonse Zomwe Zili" else "All Available Crops"
    fun getSearchResultsTitle(context: Context): String = if (isChichewa(context)) "Zotsatira Zofufuza" else "Search Results"
    fun getNoCropsFound(context: Context, query: String): String = if (isChichewa(context)) "Palibe mbewu yopezeka ya \"$query\"" else "No crops found matching \"$query\""

    // Reminders Screen Strings
    fun getRemindersHeaderTitle(context: Context): String = if (isChichewa(context)) "Zikumbutso" else "Reminders"
    fun getTabUpcoming(context: Context): String = if (isChichewa(context)) "Zikubwera" else "Upcoming"
    fun getTabCompleted(context: Context): String = if (isChichewa(context)) "Zotsirizidwa" else "Completed"
    fun getNoUpcoming(context: Context): String = if (isChichewa(context)) "Palibe zikumbutso zomwe zikubwera" else "No upcoming reminders"
    fun getNoCompleted(context: Context): String = if (isChichewa(context)) "Palibe zikumbutso zomwe zatsirizidwa" else "No completed reminders"
    fun getAddReminderButton(context: Context): String = if (isChichewa(context)) "Onjezani Chikumbutso" else "Add Reminder"

    fun getAddReminderDialogTitle(context: Context): String = if (isChichewa(context)) "Onjezani Chikumbutso" else "Add Reminder"
    fun getEditReminderDialogTitle(context: Context): String = if (isChichewa(context)) "Sinthani Chikumbutso" else "Edit Reminder"
    fun getReminderTitleFieldLabel(context: Context): String = if (isChichewa(context)) "Mutu wa Chikumbutso" else "Reminder Title"
    fun getSelectDateTimeLabel(context: Context): String = if (isChichewa(context)) "Sankhani Tsiku ndi Nthawi" else "Select Date & Time"
    fun getRelatedCropLabel(context: Context): String = if (isChichewa(context)) "Mbewu Yokhudzana Nayo (Zosankha)" else "Related Crop (Optional)"
    fun getScheduledForPrefix(context: Context): String = if (isChichewa(context)) "Yaikidwa pa:" else "Scheduled for:"
    fun getMarkCompletedButton(context: Context): String = if (isChichewa(context)) "Chitsirizidwe" else "Mark as Completed"
    fun getMarkUpcomingButton(context: Context): String = if (isChichewa(context)) "Chikhalenso Zikubwera" else "Mark as Upcoming"
    fun getDeleteReminderButton(context: Context): String = if (isChichewa(context)) "Fufutani Chikumbutso" else "Delete Reminder"
    fun getSaveChangesButton(context: Context): String = if (isChichewa(context)) "Sungani Kusintha" else "Save Changes"
    fun getCancelButton(context: Context): String = if (isChichewa(context)) "Lekani" else "Cancel"

    // Citation Disclaimers
    fun getCitationTitle(context: Context): String =
        if (isChichewa(context)) "Umboni Wosonkhanitsa Zinthu" else "Agronomic Data Citation"

    fun getCitationBody(context: Context): String =
        if (isChichewa(context))
            "Zitsogozo za mbeu ndi kalendala zaulimi zasonkhanitsidwa kuchokera m'mabuku a Unduna wa Zaulimi ndi DAES m'Malawi."
        else
            "Farming guides and seasonal advice compiled from standard extension literature by the Ministry of Agriculture & DAES, Malawi."

    // Agronomic Section Titles
    fun getPlantingTitle(context: Context): String = if (isChichewa(context)) "1. Chitsogozo Chodzala" else "1. Planting Guide"
    fun getSpacingTitle(context: Context): String = if (isChichewa(context)) "2. Miyeso Ndi Mzere" else "2. Spacing & Plant Population"
    fun getFertilizerTitle(context: Context): String = if (isChichewa(context)) "3. Kuthira Feteleza" else "3. Fertilizer Application"
    fun getWeedingTitle(context: Context): String = if (isChichewa(context)) "4. Kupala Udzu" else "4. Weeding Schedule"
    fun getHarvestingTitle(context: Context): String = if (isChichewa(context)) "5. Kukolola Ndi Kusunga" else "5. Harvesting & Storage"

    // Crop Names & Categories Localization Helper
    fun getLocalizedCropName(context: Context, englishName: String): String {
        if (!isChichewa(context)) return englishName
        return when (englishName.lowercase()) {
            "maize" -> "Chimanga"
            "beans" -> "Nyemba"
            "groundnuts" -> "Mtedza"
            "soybeans" -> "Soya"
            "cassava" -> "Chinangwa"
            "sweet potatoes", "sweet_potatoes" -> "Mbatata"
            "tomatoes", "tomato" -> "Tomatoes"
            "cabbage" -> "Kabichi"
            "carrots" -> "Karoti"
            "sorghum" -> "Mapira"
            else -> englishName
        }
    }
}
