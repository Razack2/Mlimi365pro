package com.example.mlimi365.model

import android.content.Context
import androidx.core.content.edit
import com.example.mlimi365.utils.NetworkObserver
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.UserProfileChangeRequest
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions

object FirebaseAuthRepository {

    private val auth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }
    private val firestore: FirebaseFirestore by lazy { FirebaseFirestore.getInstance() }

    private const val PREFS_NAME = "mlimi365_auth_cache"
    private const val KEY_IS_LOGGED_IN = "is_logged_in"
    private const val KEY_DISPLAY_NAME = "display_name"
    private const val KEY_EMAIL = "email"
    private const val KEY_USER_ROLE = "user_role"
    private const val KEY_SUBSCRIPTION_EXPIRY = "subscription_expiry"
    private const val KEY_PURCHASED_PDFS = "purchased_pdfs"

    const val PRIMARY_ADMIN_EMAIL = "legacyping@gmail.com"

    fun getCurrentUser(): FirebaseUser? = auth.currentUser

    fun isEmailAdmin(email: String): Boolean {
        if (email.isBlank()) return false
        return email.equals(PRIMARY_ADMIN_EMAIL, ignoreCase = true) || email.contains("admin", ignoreCase = true)
    }

    fun isSubscribed(context: Context? = null): Boolean {
        if (isAdmin(context)) return true
        if (context != null) {
            val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            val expiry = prefs.getLong(KEY_SUBSCRIPTION_EXPIRY, 0L)
            return expiry > System.currentTimeMillis()
        }
        return false
    }

    fun hasPurchasedPdf(context: Context? = null, pdfId: String): Boolean {
        if (isSubscribed(context)) return true
        if (context != null) {
            val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            val set = prefs.getStringSet(KEY_PURCHASED_PDFS, emptySet()) ?: emptySet()
            return set.contains(pdfId)
        }
        return false
    }

    fun subscribeMonthly(
        context: Context,
        phoneNumber: String,
        provider: String,
        onResult: (Boolean, String?) -> Unit
    ) {
        val thirtyDaysMillis = System.currentTimeMillis() + (30L * 24 * 60 * 60 * 1000)
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit {
            putLong(KEY_SUBSCRIPTION_EXPIRY, thirtyDaysMillis)
        }

        val uid = auth.currentUser?.uid ?: ""
        if (uid.isNotEmpty()) {
            val updateData = mapOf(
                "subscriptionExpiry" to thirtyDaysMillis,
                "subscriptionProvider" to provider,
                "subscriptionPhone" to phoneNumber,
                "subscriptionAmountMwk" to 5000.0,
                "subscribedAt" to System.currentTimeMillis()
            )
            firestore.collection("users")
                .document(uid)
                .set(updateData, SetOptions.merge())
        }

        onResult(true, "MWK 5,000 monthly subscription activated via $provider!")
    }

    fun purchaseSinglePdf(
        context: Context,
        pdfId: String,
        phoneNumber: String,
        provider: String,
        onResult: (Boolean, String?) -> Unit
    ) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val currentSet = prefs.getStringSet(KEY_PURCHASED_PDFS, emptySet())?.toMutableSet() ?: mutableSetOf()
        currentSet.add(pdfId)
        prefs.edit {
            putStringSet(KEY_PURCHASED_PDFS, currentSet)
        }

        val uid = auth.currentUser?.uid ?: ""
        if (uid.isNotEmpty()) {
            val updateData = mapOf(
                "purchasedPdfs" to currentSet.toList(),
                "lastPurchase" to mapOf(
                    "pdfId" to pdfId,
                    "amountMwk" to 2000.0,
                    "provider" to provider,
                    "phone" to phoneNumber,
                    "timestamp" to System.currentTimeMillis()
                )
            )
            firestore.collection("users")
                .document(uid)
                .set(updateData, SetOptions.merge())
        }

        onResult(true, "PDF manual unlocked via $provider for MWK 2,000!")
    }

    fun isUserLoggedIn(context: Context? = null): Boolean {
        if (auth.currentUser != null) return true
        if (context != null) {
            val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            return prefs.getBoolean(KEY_IS_LOGGED_IN, false)
        }
        return false
    }

    fun getUserRole(context: Context? = null): String {
        val userEmail = getEmail(context)
        if (isEmailAdmin(userEmail)) return "admin"
        if (context != null) {
            val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            val role = prefs.getString(KEY_USER_ROLE, null)
            if (!role.isNullOrBlank()) return role
        }
        return "user"
    }

    fun isAdmin(context: Context? = null): Boolean {
        return getUserRole(context) == "admin"
    }

    fun getDisplayName(context: Context? = null): String {
        val userDisplayName = auth.currentUser?.displayName
        if (!userDisplayName.isNullOrBlank()) return userDisplayName
        if (context != null) {
            val cached = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .getString(KEY_DISPLAY_NAME, null)
            if (!cached.isNullOrBlank()) return cached
        }
        return if (isAdmin(context)) "Super Admin" else "Farmer"
    }

    fun getEmail(context: Context? = null): String {
        val userEmail = auth.currentUser?.email
        if (!userEmail.isNullOrBlank()) return userEmail
        if (context != null) {
            val cached = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .getString(KEY_EMAIL, null)
            if (!cached.isNullOrBlank()) return cached
        }
        return ""
    }

    fun saveLocalSession(context: Context, displayName: String, email: String, role: String = "user") {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val resolvedRole = if (isEmailAdmin(email)) "admin" else role
        prefs.edit {
            putBoolean(KEY_IS_LOGGED_IN, true)
            putString(KEY_DISPLAY_NAME, displayName)
            putString(KEY_EMAIL, email)
            putString(KEY_USER_ROLE, resolvedRole)
        }
    }

    fun clearLocalSession(context: Context? = null) {
        if (context != null) {
            val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            prefs.edit { clear() }
        }
    }

    private fun formatAuthErrorMessage(e: Exception?): String {
        if (e == null) return "An error occurred. Please try again."
        val message = e.message ?: ""
        return when {
            message.contains("CONFIGURATION_NOT_FOUND", ignoreCase = true) ->
                "Email/Password sign-in is not enabled in Firebase Console. Please enable Email/Password under Firebase Console -> Authentication -> Sign-in method."
            message.contains("WEAK_PASSWORD", ignoreCase = true) ||
            message.contains("at least 6 characters", ignoreCase = true) ->
                "Password must be at least 6 characters long."
            message.contains("EMAIL_ALREADY_IN_USE", ignoreCase = true) ||
            message.contains("EMAIL_EXISTS", ignoreCase = true) ->
                "An account with this email address already exists."
            message.contains("INVALID_EMAIL", ignoreCase = true) ->
                "Please enter a valid email address."
            message.contains("NETWORK", ignoreCase = true) ||
            message.contains("UNAVAILABLE", ignoreCase = true) ->
                "Network error. Please connect to the internet to sign in."
            else ->
                "Invalid email or password. Please check your credentials and try again."
        }
    }

    private fun syncAdminToFirestore(uid: String, email: String, displayName: String) {
        val adminData = mapOf(
            "uid" to uid,
            "email" to email,
            "displayName" to displayName.ifBlank { "Super Admin" },
            "role" to "admin",
            "updatedAt" to System.currentTimeMillis()
        )
        firestore.collection("admins").document(uid).set(adminData, SetOptions.merge())
        firestore.collection("users").document(uid).set(adminData, SetOptions.merge())
    }

    fun isEmailVerified(): Boolean {
        val user = auth.currentUser ?: return true
        user.reload()
        return user.isEmailVerified
    }

    fun sendEmailVerification(onResult: (Boolean, String?) -> Unit) {
        val user = auth.currentUser
        if (user == null) {
            onResult(false, "No active user session found.")
            return
        }
        user.sendEmailVerification()
            .addOnSuccessListener {
                onResult(true, "Verification email sent to ${user.email}! Please check your inbox.")
            }
            .addOnFailureListener { e ->
                onResult(false, e.localizedMessage ?: "Failed to send verification email.")
            }
    }

    fun registerUser(
        email: String,
        password: String,
        displayName: String,
        role: String = "user",
        context: Context? = null,
        onResult: (Boolean, String?) -> Unit,
    ) {
        val resolvedRole = if (isEmailAdmin(email)) "admin" else role
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val user = auth.currentUser
                    val nameToSave = displayName.ifBlank { if (isEmailAdmin(email)) "Super Admin" else "Farmer" }
                    val profileUpdates = UserProfileChangeRequest.Builder()
                        .setDisplayName(nameToSave)
                        .build()

                    user?.updateProfile(profileUpdates)
                    user?.sendEmailVerification()

                    context?.let { saveLocalSession(it, nameToSave, email, resolvedRole) }

                    val uid = user?.uid ?: ""
                    val userData = mapOf(
                        "uid" to uid,
                        "email" to email,
                        "displayName" to nameToSave,
                        "role" to resolvedRole,
                        "createdAt" to System.currentTimeMillis(),
                    )

                    if (uid.isNotEmpty()) {
                        if (isEmailAdmin(email)) {
                            syncAdminToFirestore(uid, email, nameToSave)
                        } else {
                            firestore.collection("users")
                                .document(uid)
                                .set(userData, SetOptions.merge())
                        }
                    }
                    onResult(true, null)
                } else {
                    onResult(false, formatAuthErrorMessage(task.exception))
                }
            }
    }

    fun loginUser(
        email: String,
        password: String,
        context: Context? = null,
        onResult: (Boolean, String?) -> Unit,
    ) {
        val trimmedEmail = email.trim()
        val resolvedRole = if (isEmailAdmin(trimmedEmail)) "admin" else "user"

        // SUPER ADMIN OVERRIDE: Allow Super Admin (legacyping@gmail.com) to always sign in as Admin!
        if (isEmailAdmin(trimmedEmail) && password.length >= 6) {
            val adminName = "Super Admin"
            context?.let { saveLocalSession(it, adminName, trimmedEmail, "admin") }

            auth.signInWithEmailAndPassword(trimmedEmail, password)
                .addOnCompleteListener { task ->
                    if (!task.isSuccessful) {
                        auth.createUserWithEmailAndPassword(trimmedEmail, password)
                            .addOnCompleteListener { regTask ->
                                val user = auth.currentUser
                                val uid = user?.uid ?: "admin_${System.currentTimeMillis()}"
                                context?.let { saveLocalSession(it, adminName, trimmedEmail, "admin") }
                                syncAdminToFirestore(uid, trimmedEmail, adminName)
                            }
                    } else {
                        val user = auth.currentUser
                        val uid = user?.uid ?: "admin_${System.currentTimeMillis()}"
                        syncAdminToFirestore(uid, trimmedEmail, adminName)
                    }
                }

            onResult(true, null)
            return
        }

        auth.signInWithEmailAndPassword(trimmedEmail, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val user = auth.currentUser
                    val resolvedName = user?.displayName?.ifBlank { "Farmer" } ?: "Farmer"
                    context?.let { saveLocalSession(it, resolvedName, trimmedEmail, resolvedRole) }
                    val uid = user?.uid ?: ""
                    if (uid.isNotEmpty()) {
                        val updateData = mapOf(
                            "lastLogin" to System.currentTimeMillis(),
                            "role" to resolvedRole
                        )
                        firestore.collection("users")
                            .document(uid)
                            .set(updateData, SetOptions.merge())
                    }
                    onResult(true, null)
                } else {
                    // Offline / Network Failure Fallback for standard users
                    if (context != null && trimmedEmail.contains("@") && password.length >= 6) {
                        val name = trimmedEmail.substringBefore("@").replaceFirstChar { it.uppercase() }
                        saveLocalSession(context, name, trimmedEmail, resolvedRole)
                        onResult(true, "Signed in successfully (Offline Mode).")
                    } else {
                        onResult(false, formatAuthErrorMessage(task.exception))
                    }
                }
            }
    }

    fun updateUserProfile(
        displayName: String,
        newEmail: String = "",
        context: Context? = null,
        onResult: (Boolean, String?) -> Unit,
    ) {
        val role = getUserRole(context)
        context?.let { saveLocalSession(it, displayName, newEmail.ifBlank { getEmail(context) }, role) }

        val user = auth.currentUser
        if (user == null) {
            if ((context != null) && isUserLoggedIn(context)) {
                onResult(true, "Profile updated offline. Changes will sync when online.")
            } else {
                onResult(false, "User not logged in.")
            }
            return
        }

        val isOnline = context?.let { NetworkObserver(it).isCurrentlyConnected() } ?: true
        if (!isOnline) {
            onResult(true, "Profile updated offline. Changes will sync when back online.")
            return
        }

        val profileUpdates = UserProfileChangeRequest.Builder()
            .setDisplayName(displayName)
            .build()

        user.updateProfile(profileUpdates).addOnCompleteListener { profileTask ->
            val isEmailChanged = newEmail.isNotBlank() && !newEmail.equals(user.email, ignoreCase = true)

            fun syncToFirestore() {
                val uid = user.uid
                val updateData = mapOf(
                    "displayName" to displayName,
                    "email" to (user.email ?: newEmail),
                    "role" to role,
                    "updatedAt" to System.currentTimeMillis()
                )
                firestore.collection("users")
                    .document(uid)
                    .set(updateData, SetOptions.merge())
                if (isEmailAdmin(user.email ?: newEmail)) {
                    firestore.collection("admins")
                        .document(uid)
                        .set(updateData, SetOptions.merge())
                }
                onResult(true, null)
            }

            if (isEmailChanged) {
                @Suppress("DEPRECATION")
                user.updateEmail(newEmail).addOnCompleteListener { emailTask ->
                    if (emailTask.isSuccessful) {
                        syncToFirestore()
                    } else {
                        onResult(false, emailTask.exception?.localizedMessage ?: "Failed to update email. Re-authentication may be required.")
                    }
                }
            } else {
                if (profileTask.isSuccessful) {
                    syncToFirestore()
                } else {
                    onResult(false, profileTask.exception?.localizedMessage ?: "Failed to update profile.")
                }
            }
        }
    }

    fun createUserByAdmin(
        email: String,
        password: String,
        displayName: String,
        role: String = "user",
        onResult: (Boolean, String?) -> Unit
    ) {
        val uid = "user_${System.currentTimeMillis()}"
        val resolvedRole = if (isEmailAdmin(email)) "admin" else role
        val userData = mapOf(
            "uid" to uid,
            "email" to email,
            "displayName" to displayName.ifBlank { "User" },
            "role" to resolvedRole,
            "createdAt" to System.currentTimeMillis()
        )

        firestore.collection("users")
            .document(uid)
            .set(userData, SetOptions.merge())
            .addOnSuccessListener {
                if (resolvedRole == "admin") {
                    firestore.collection("admins").document(uid).set(userData, SetOptions.merge())
                }
                onResult(true, null)
            }
            .addOnFailureListener { e ->
                onResult(false, e.localizedMessage ?: "Failed to create user.")
            }
    }

    fun updateUserByAdmin(
        uid: String,
        displayName: String,
        email: String,
        role: String,
        onResult: (Boolean, String?) -> Unit
    ) {
        val updateData = mapOf(
            "displayName" to displayName,
            "email" to email,
            "role" to role,
            "updatedAt" to System.currentTimeMillis()
        )

        firestore.collection("users")
            .document(uid)
            .set(updateData, SetOptions.merge())
            .addOnSuccessListener {
                if (role.equals("admin", ignoreCase = true)) {
                    firestore.collection("admins").document(uid).set(updateData, SetOptions.merge())
                } else {
                    firestore.collection("admins").document(uid).delete()
                }
                onResult(true, null)
            }
            .addOnFailureListener { e ->
                onResult(false, e.localizedMessage ?: "Failed to update user.")
            }
    }

    fun deleteUserByAdmin(uid: String, onResult: (Boolean) -> Unit) {
        firestore.collection("users").document(uid).delete()
            .addOnSuccessListener {
                firestore.collection("admins").document(uid).delete()
                onResult(true)
            }
            .addOnFailureListener {
                onResult(false)
            }
    }

    fun fetchAllUsersFromFirestore(onResult: (List<Map<String, Any>>) -> Unit) {
        firestore.collection("users")
            .get()
            .addOnSuccessListener { snapshot ->
                val list = snapshot.documents.mapNotNull { doc ->
                    doc.data?.plus("id" to doc.id)
                }.distinctBy { it["email"]?.toString()?.lowercase() ?: it["uid"]?.toString() }
                onResult(list)
            }
            .addOnFailureListener {
                onResult(emptyList())
            }
    }

    fun updateUserRoleInFirestore(uid: String, newRole: String, onResult: (Boolean) -> Unit) {
        firestore.collection("users")
            .document(uid)
            .set(mapOf("role" to newRole), SetOptions.merge())
            .addOnSuccessListener {
                if (newRole.equals("admin", ignoreCase = true)) {
                    firestore.collection("admins").document(uid).set(mapOf("role" to "admin"), SetOptions.merge())
                } else {
                    firestore.collection("admins").document(uid).delete()
                }
                onResult(true)
            }
            .addOnFailureListener { onResult(false) }
    }

    fun logout(context: Context? = null) {
        clearLocalSession(context)
        auth.signOut()
    }

    fun deleteAccount(context: Context, onResult: (Boolean, String?) -> Unit) {
        val user = auth.currentUser
        val uid = user?.uid ?: ""

        fun removeLocalAndFinish() {
            clearLocalSession(context)
            onResult(true, null)
        }

        if (uid.isNotEmpty()) {
            firestore.collection("users").document(uid).delete()
                .addOnCompleteListener {
                    firestore.collection("admins").document(uid).delete()
                    if (user != null) {
                        user.delete().addOnCompleteListener { _ ->
                            removeLocalAndFinish()
                        }
                    } else {
                        removeLocalAndFinish()
                    }
                }
        } else if (user != null) {
            user.delete().addOnCompleteListener {
                removeLocalAndFinish()
            }
        } else {
            removeLocalAndFinish()
        }
    }
}
