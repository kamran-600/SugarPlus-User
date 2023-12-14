package com.sugerplus.util

import java.math.RoundingMode
import java.text.DecimalFormat

fun Double.roundOffDecimal(): String {
    String.format("%.0f", this)
    return String.format("%.0f", this)
}


fun Double.roundOffDecimalWithTwo(): Double? {
    val df = DecimalFormat("#.##")
    df.roundingMode = RoundingMode.UP
    return df.format(this).toDoubleOrNull()
}

fun Double.roundOffDecimalWithOne(): Double? {
    val df = DecimalFormat("#.#")
    df.roundingMode = RoundingMode.FLOOR
    return df.format(this).toDoubleOrNull()
}