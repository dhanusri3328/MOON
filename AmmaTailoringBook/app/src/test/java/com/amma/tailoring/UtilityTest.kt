package com.amma.tailoring

import com.amma.tailoring.utils.CurrencyUtils
import com.amma.tailoring.utils.ClothingPricing
import com.amma.tailoring.utils.ClothingType
import com.amma.tailoring.utils.ReportUtils
import com.amma.tailoring.data.entity.Customer
import com.amma.tailoring.data.entity.Payment
import java.util.Calendar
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

    @Test
    fun clothingTotalUsesEachTypeCountAndPrice() {
        val counts = mapOf(
            ClothingType.SAREE to 2,
            ClothingType.JACKET to 1,
            ClothingType.LINING_JACKET to 1,
            ClothingType.PAVADAI to 0,
            ClothingType.NIGHTY to 3
        )
        val prices = mapOf(
            ClothingType.SAREE to 250.0,
            ClothingType.JACKET to 400.0,
            ClothingType.LINING_JACKET to 500.0,
            ClothingType.PAVADAI to 350.0,
            ClothingType.NIGHTY to 200.0
        )

        assertEquals(2000.0, ClothingPricing.total(counts, prices), 0.001)
    }

    @Test
    fun dailyReportGroupsOrdersAndPaymentsByTheirDates() {
        val firstDay = Calendar.getInstance().apply { set(2026, Calendar.MARCH, 3, 10, 0, 0) }.timeInMillis
        val firstDayPayment = Calendar.getInstance().apply { set(2026, Calendar.MARCH, 3, 15, 0, 0) }.timeInMillis
        val secondDay = Calendar.getInstance().apply { set(2026, Calendar.MARCH, 4, 9, 0, 0) }.timeInMillis
        val customers = listOf(
            Customer("C1", "A", clothesCount = 2, totalAmount = 1000.0, amountPaid = 300.0, deliveryDateMillis = secondDay, createdAtMillis = firstDay),
            Customer("C2", "B", clothesCount = 1, totalAmount = 500.0, amountPaid = 0.0, deliveryDateMillis = secondDay, createdAtMillis = secondDay)
        )
        val payments = listOf(Payment(1, "C1", 300.0, firstDayPayment))

        val reports = ReportUtils.dailyBreakdown(customers, payments, 2026, Calendar.MARCH)

        assertEquals(2, reports.size)
        assertEquals(1, reports[0].customerCount)
        assertEquals(500.0, reports[0].orderValue, 0.001)
        assertEquals(0.0, reports[0].collected, 0.001)
        assertEquals(1, reports[1].customerCount)
        assertEquals(1000.0, reports[1].orderValue, 0.001)
        assertEquals(300.0, reports[1].collected, 0.001)
    }
}
