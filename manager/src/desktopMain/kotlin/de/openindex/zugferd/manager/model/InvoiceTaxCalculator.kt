package de.openindex.zugferd.manager.model

import java.math.BigDecimal
import java.math.RoundingMode

object InvoiceTaxCalculator {

    fun calculateVat(
        netAmount: BigDecimal,
        vatPercent: BigDecimal
    ): BigDecimal {
        return netAmount
            .multiply(vatPercent)
            .divide(BigDecimal("100"))
            .setScale(2, RoundingMode.HALF_UP)
    }

    fun calculateUnroundedNet(
        items: List<Item>
    ): BigDecimal {

        return items.fold(BigDecimal.ZERO) { total, item ->

            val quantity = item.quantity.toBigDecimal()
            val price = item.price.toBigDecimal()

            val positionNet = quantity.multiply(price)

            total.add(positionNet)
        }
    }
}