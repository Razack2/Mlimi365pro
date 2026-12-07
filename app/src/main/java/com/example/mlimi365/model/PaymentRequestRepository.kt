package com.example.mlimi365.model

import android.content.Context
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions

object PaymentRequestRepository {

    private val firestore by lazy { FirebaseFirestore.getInstance() }
    private const val COLLECTION_REQUESTS = "payment_requests"

    fun submitPaymentRequest(
        context: Context,
        amount: Double,
        itemType: String, // "subscription" or "pdf"
        itemId: String,
        phone: String,
        transactionRef: String,
        onResult: (Boolean, String?) -> Unit
    ) {
        val reqId = "req_${System.currentTimeMillis()}"
        val userEmail = FirebaseAuthRepository.getEmail(context)
        val uid = FirebaseAuthRepository.getCurrentUser()?.uid ?: "guest"

        val requestData = mapOf(
            "id" to reqId,
            "userEmail" to userEmail,
            "userUid" to uid,
            "amount" to amount,
            "itemType" to itemType,
            "itemId" to itemId,
            "phone" to phone,
            "transactionRef" to transactionRef,
            "status" to "pending",
            "createdAt" to System.currentTimeMillis()
        )

        firestore.collection(COLLECTION_REQUESTS)
            .document(reqId)
            .set(requestData)
            .addOnSuccessListener {
                onResult(true, "Payment proof submitted successfully! Admin will verify and unlock your resource.")
            }
            .addOnFailureListener { e ->
                onResult(false, e.localizedMessage ?: "Failed to submit payment request.")
            }
    }

    fun fetchPaymentRequests(onResult: (List<Map<String, Any>>) -> Unit) {
        firestore.collection(COLLECTION_REQUESTS)
            .get()
            .addOnSuccessListener { snapshot ->
                val list = snapshot.documents.mapNotNull { doc ->
                    doc.data?.plus("id" to doc.id)
                }
                onResult(list)
            }
            .addOnFailureListener {
                onResult(emptyList())
            }
    }

    fun approvePaymentRequest(
        reqId: String,
        userUid: String,
        itemType: String,
        itemId: String,
        onResult: (Boolean) -> Unit
    ) {
        // 1. Mark request as approved
        firestore.collection(COLLECTION_REQUESTS)
            .document(reqId)
            .set(mapOf("status" to "approved"), SetOptions.merge())
            .addOnSuccessListener {
                // 2. Unlock resource for user
                if (itemType == "subscription") {
                    val thirtyDaysMillis = System.currentTimeMillis() + (30L * 24 * 60 * 60 * 1000)
                    firestore.collection("users")
                        .document(userUid)
                        .set(mapOf("subscriptionExpiry" to thirtyDaysMillis), SetOptions.merge())
                        .addOnSuccessListener { onResult(true) }
                        .addOnFailureListener { onResult(false) }
                } else if (itemType == "pdf") {
                    // Fetch existing purchased pdfs and add itemId
                    firestore.collection("users").document(userUid).get()
                        .addOnSuccessListener { doc ->
                            val currentPdfs = (doc.get("purchasedPdfs") as? List<*>)?.mapNotNull { it?.toString() }?.toMutableList() ?: mutableListOf()
                            if (!currentPdfs.contains(itemId)) currentPdfs.add(itemId)
                            firestore.collection("users")
                                .document(userUid)
                                .set(mapOf("purchasedPdfs" to currentPdfs), SetOptions.merge())
                                .addOnSuccessListener { onResult(true) }
                                .addOnFailureListener { onResult(false) }
                        }
                        .addOnFailureListener { onResult(false) }
                } else {
                    onResult(true)
                }
            }
            .addOnFailureListener { onResult(false) }
    }

    fun rejectPaymentRequest(reqId: String, onResult: (Boolean) -> Unit) {
        firestore.collection(COLLECTION_REQUESTS)
            .document(reqId)
            .set(mapOf("status" to "rejected"), SetOptions.merge())
            .addOnSuccessListener { onResult(true) }
            .addOnFailureListener { onResult(false) }
    }
}
