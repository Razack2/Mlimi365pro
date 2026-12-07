package com.example.mlimi365.ui.components

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mlimi365.model.FarmingPdf
import com.example.mlimi365.model.PaymentRequestRepository
import kotlinx.coroutines.launch

private val HomeGreen = Color(0xFF205338)
private val LightGreen = Color(0xFFEDF6F0)
private val DarkText = Color(0xFF111827)
private val MutedText = Color(0xFF64748B)

@Composable
fun PaymentModalDialog(
    targetPdf: FarmingPdf? = null,
    onDismiss: () -> Unit,
    onSuccess: () -> Unit
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    var isSubscriptionOption by remember { mutableStateOf(targetPdf == null) }
    var phoneInput by remember { mutableStateOf("") }
    var transactionRef by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val amountMwk = if (isSubscriptionOption) 5000.0 else (targetPdf?.priceMwk ?: 2000.0)

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(Color(0xFFFEF3C7), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Lock, contentDescription = null, tint = Color(0xFFD97706), modifier = Modifier.size(20.dp))
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = if (isSubscriptionOption) "Monthly Subscription" else "Unlock PDF Manual",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = DarkText
                    )
                    Text(
                        text = "Airtel Agent Transfer & Verification",
                        fontSize = 12.sp,
                        color = MutedText
                    )
                }
            }
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                errorMessage?.let { msg ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFEE2E2)),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Row(modifier = Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.ErrorOutline, contentDescription = null, tint = Color(0xFFDC2626), modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(msg, fontSize = 12.sp, color = Color(0xFF991B1B), fontWeight = FontWeight.Bold)
                        }
                    }
                }

                // Option Selection Cards (If PDF selected)
                if (targetPdf != null) {
                    Text("Select Payment Option:", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = DarkText)

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { isSubscriptionOption = false },
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (!isSubscriptionOption) LightGreen else Color(0xFFF8FAFC)
                        ),
                        border = if (!isSubscriptionOption) BorderStroke(1.5.dp, HomeGreen) else BorderStroke(1.dp, Color(0xFFE2E8F0))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Buy This PDF Manual Only", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = DarkText)
                                Text("MWK 2,000 • Single Purchase", fontSize = 11.sp, color = MutedText)
                            }
                            RadioButton(
                                selected = !isSubscriptionOption,
                                onClick = { isSubscriptionOption = false },
                                colors = RadioButtonDefaults.colors(selectedColor = HomeGreen)
                            )
                        }
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { isSubscriptionOption = true },
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSubscriptionOption) Color(0xFFFEF3C7) else Color(0xFFF8FAFC)
                        ),
                        border = if (isSubscriptionOption) BorderStroke(1.5.dp, Color(0xFFD97706)) else BorderStroke(1.dp, Color(0xFFE2E8F0))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFD97706), modifier = Modifier.size(14.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Full Monthly Subscription", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFF92400E))
                                }
                                Text("MWK 5,000 / Month • Unlimited Access", fontSize = 11.sp, color = Color(0xFFB45309))
                            }
                            RadioButton(
                                selected = isSubscriptionOption,
                                onClick = { isSubscriptionOption = true },
                                colors = RadioButtonDefaults.colors(selectedColor = Color(0xFFD97706))
                            )
                        }
                    }
                }

                // AIRTEL AGENT CARD
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFEF2F2)),
                    border = BorderStroke(1.5.dp, Color(0xFFDC2626))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text("🔴 Airtel Money Agent Deposit", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF991B1B))
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Send MWK ${amountMwk.toInt()} to Agent Code:", fontSize = 12.sp, color = DarkText)
                        Text("10150762", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFFDC2626))
                        Text("Name: Abdulrazack Chimwala", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = DarkText)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("After transferring, enter your phone number and transaction reference/receipt below for admin verification.", fontSize = 11.sp, color = MutedText)
                    }
                }

                OutlinedTextField(
                    value = phoneInput,
                    onValueChange = { input ->
                        val digitsOnly = input.filter { it.isDigit() }.take(10)
                        phoneInput = digitsOnly
                        errorMessage = null
                    },
                    label = { Text("Your Phone Number (10 Digits)") },
                    placeholder = { Text("e.g. 0991234567") },
                    leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = HomeGreen,
                        unfocusedBorderColor = Color(0xFFCBD5E1)
                    )
                )

                OutlinedTextField(
                    value = transactionRef,
                    onValueChange = { transactionRef = it; errorMessage = null },
                    label = { Text("Transaction Reference / Receipt ID") },
                    placeholder = { Text("e.g. PP260101... or TXN12345") },
                    leadingIcon = { Icon(Icons.Default.Receipt, contentDescription = null) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = HomeGreen,
                        unfocusedBorderColor = Color(0xFFCBD5E1)
                    )
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (phoneInput.length != 10 || !phoneInput.startsWith("0")) {
                        errorMessage = "Phone number must be exactly 10 digits starting with 0."
                        return@Button
                    }
                    if (transactionRef.isBlank()) {
                        errorMessage = "Please enter your transaction reference or receipt number."
                        return@Button
                    }

                    coroutineScope.launch {
                        isLoading = true
                        errorMessage = null

                        val itemType = if (isSubscriptionOption) "subscription" else "pdf"
                        val itemId = targetPdf?.id ?: "subscription_monthly"

                        PaymentRequestRepository.submitPaymentRequest(
                            context = context,
                            amount = amountMwk,
                            itemType = itemType,
                            itemId = itemId,
                            phone = phoneInput.trim(),
                            transactionRef = transactionRef.trim()
                        ) { success, msg ->
                            isLoading = false
                            if (success) {
                                Toast.makeText(context, msg ?: "Submitted for admin verification!", Toast.LENGTH_LONG).show()
                                onDismiss()
                            } else {
                                errorMessage = msg ?: "Failed to submit payment proof."
                            }
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = HomeGreen),
                enabled = !isLoading
            ) {
                if (isLoading) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        CircularProgressIndicator(color = Color.White, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Submitting Proof...", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                } else {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Submit Payment Proof for Verification",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = MutedText)
            }
        }
    )
}
