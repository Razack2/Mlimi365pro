package com.example.mlimi365.utils

object PayChanguConfig {

    /**
     * =========================================================================
     * PAYCHANGU PAYMENT GATEWAY CONFIGURATION (MALAWI)
     * =========================================================================
     * Replace [PAYCHANGU_SECRET_KEY] with your live Secret Key from PayChangu Dashboard:
     * https://paychangu.com
     */
    const val PAYCHANGU_SECRET_KEY = "sec-key-your-live-paychangu-secret-key-here"

    /**
     * PayChangu Public API Key.
     */
    const val PAYCHANGU_PUBLIC_KEY = "pub-key-your-live-paychangu-public-key-here"

    /**
     * PayChangu API Endpoints.
     */
    const val PAYCHANGU_CHARGE_URL = "https://api.paychangu.com/mobile-money/payments"
    const val PAYCHANGU_VERIFY_URL = "https://api.paychangu.com/verify-payment"
}
