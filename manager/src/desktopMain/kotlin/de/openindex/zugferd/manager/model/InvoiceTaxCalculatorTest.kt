package de.openindex.zugferd.manager.model

import java.math.BigDecimal

fun main() {
    val netAmount = BigDecimal("118.605109243697")
    val vatPercent = BigDecimal("19")

    val result = InvoiceTaxCalculator.calculateVat(
        netAmount,
        vatPercent
    )

    println("Berechnete Umsatzsteuer: $result")

    check(result.compareTo(BigDecimal("22.53")) == 0) {
        "Fehler: Erwartet wurden 22.53 Euro, erhalten: $result"
    }

    println("Test erfolgreich!")
}