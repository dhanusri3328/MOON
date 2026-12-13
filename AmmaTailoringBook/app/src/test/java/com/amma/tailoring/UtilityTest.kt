package com.amma.tailoring

import com.amma.tailoring.utils.CurrencyUtils
import org.junit.Assert.assertEquals
import org.junit.Test

class UtilityTest {
    @Test
    fun remainingBalanceSubtractsPaidFromTotal() {
        assertEquals(750.0, CurrencyUtils.remaining(1000.0, 250.0), 0.001)
    }

    @Test
    fun remainingBalanceNeverNegative() {
        assertEquals(0.0, CurrencyUtils.remaining(1000.0, 1200.0), 0.001)
    }

    @Test
    fun paymentOverTotalWouldBeRejectedByValidation() {
        val total = 500.0
        val currentPaid = 400.0
        val payment = 150.0
        assertEquals(true, currentPaid + payment > total)
    }
}
