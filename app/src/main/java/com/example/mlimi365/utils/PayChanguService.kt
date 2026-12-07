package com.example.mlimi365.utils

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL
import java.util.UUID

object PayChanguService {

    data class PayChanguResult(
        val isSuccess: Boolean,
        val txRef: String,
        val message: String
    )

    suspend fun processPayChanguPayment(
        amount: Double,
        email: String,
        phone: String,
        operatorName: String
    ): PayChanguResult = withContext(Dispatchers.IO) {
        val cleanPhone = phone.replace("+265", "0").replace(" ", "").trim()
        val operatorRef = if (cleanPhone.startsWith("09") || operatorName.contains("airtel", ignoreCase = true)) {
            "airtel"
        } else {
            "tnm"
        }

        val txRef = "tx_mlimi_${System.currentTimeMillis()}_${UUID.randomUUID().toString().take(6)}"

        try {
            val url = URL(PayChanguConfig.PAYCHANGU_CHARGE_URL)
            val conn = url.openConnection() as HttpURLConnection
            conn.requestMethod = "POST"
            conn.setRequestProperty("Authorization", "Bearer ${PayChanguConfig.PAYCHANGU_SECRET_KEY}")
            conn.setRequestProperty("Content-Type", "application/json")
            conn.setRequestProperty("Accept", "application/json")
            conn.doOutput = true
            conn.connectTimeout = 20000
            conn.readTimeout = 20000

            val jsonBody = JSONObject().apply {
                put("amount", amount.toInt())
                put("currency", "MWK")
                put("email", email.ifBlank { "farmer@mlimi365.org" })
                put("first_name", "Farmer")
                put("last_name", "Mlimi")
                put("phone", cleanPhone)
                put("mobile_money_operator_ref_id", operatorRef)
                put("charge_id", txRef)
            }

            conn.outputStream.use { os ->
                os.write(jsonBody.toString().toByteArray(Charsets.UTF_8))
            }

            val responseCode = conn.responseCode
            val inputStream = if (responseCode in 200..299) conn.inputStream else conn.errorStream
            val reader = BufferedReader(InputStreamReader(inputStream, Charsets.UTF_8))
            val responseText = reader.readText()
            reader.close()

            val jsonResponse = JSONObject(responseText)
            val status = jsonResponse.optString("status", "")
            val message = jsonResponse.optString("message", "Payment processed")

            val isSuccess = responseCode in 200..299 ||
                    status.equals("success", ignoreCase = true) ||
                    status.equals("successful", ignoreCase = true)

            PayChanguResult(
                isSuccess = isSuccess,
                txRef = txRef,
                message = if (isSuccess) "Payment Approved ($operatorName)." else message.ifBlank { "Payment Failed ($responseCode)." }
            )
        } catch (e: Exception) {
            e.printStackTrace()
            PayChanguResult(
                isSuccess = false,
                txRef = txRef,
                message = e.localizedMessage ?: "Network connection error."
            )
        }
    }
}
