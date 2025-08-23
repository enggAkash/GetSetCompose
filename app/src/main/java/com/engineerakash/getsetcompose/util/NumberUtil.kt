package com.engineerakash.getsetcompose.util

import java.math.BigDecimal
import java.math.RoundingMode
import java.text.DecimalFormat

object NumberUtil {

    fun String?.toDoubleOr0(): Double {
        if (this == null)
            return 0.0

        return try {
            this.toDouble()
        } catch (e: NumberFormatException) {
            e.printStackTrace()
            0.0
        }
    }

    fun String?.toFloatOr0(): Float {
        if (this == null)
            return 0f

        return try {
            this.toFloat()
        } catch (e: NumberFormatException) {
            e.printStackTrace()
            0f
        }
    }

    fun String?.strToIntOr0(): Int {
        if (this.isNullOrEmpty())
            return 0

        return try {
            this.toInt()
        } catch (e: NumberFormatException) {
            e.printStackTrace()
            0
        }
    }

    fun String?.getNumberOnlyFromString(): Int {
        if (this.isNullOrBlank())
            return 0

        return try {
            // Regular expression to find all integer sequences
            val regex = Regex("\\d+")

            // Find all matches
            val matches = regex.findAll(this)

            // Convert matches to integers
            val integers = matches.map { it.value }.joinToString().toInt()

            integers
        } catch (e: Exception) {
            e.printStackTrace()
            0
        }
    }

    fun Double.roundOffDecimal(decimalPoints: Int = 2, roundZeroAsWell: Boolean = true): String {
        var tempDecimalPoints = decimalPoints

        if (roundZeroAsWell && this == 0.0) {
            return 0.toString()
        }

        if (tempDecimalPoints < 1) {
            tempDecimalPoints = 1
            return this.toInt().toString()
        }

        var decimalPointStr = ""
        for (i in 0 until tempDecimalPoints)
            decimalPointStr += "#"

        val df = DecimalFormat("#.$decimalPointStr")
        df.minimumFractionDigits = tempDecimalPoints
        df.maximumFractionDigits = tempDecimalPoints
        df.roundingMode = RoundingMode.HALF_EVEN
        return df.format(this)
    }

    // returns: 1.100000 -> 1.10, 1.3489 -> 1.34
    fun Double.toFixDecimal(decimalPoints: Int = 2): String {
        var tempDecimalPoints = decimalPoints

        if (tempDecimalPoints < 1) {
            tempDecimalPoints = 1
            return this.toInt().toString()
        }

        var decimalPointStr = ""
        for (i in 0 until tempDecimalPoints)
            decimalPointStr += "#"

        val df = DecimalFormat("#.$decimalPointStr")
        df.minimumFractionDigits = tempDecimalPoints
        df.maximumFractionDigits = tempDecimalPoints
        return df.format(this)
    }

    fun BigDecimal.toFixDecimal(decimalPoints: Int = 2): String {
        var tempDecimalPoints = decimalPoints

        if (tempDecimalPoints < 1) {
            tempDecimalPoints = 1
            return this.toInt().toString()
        }

        var decimalPointStr = ""
        for (i in 0 until tempDecimalPoints)
            decimalPointStr += "#"

        val df = DecimalFormat("#.$decimalPointStr")
        df.minimumFractionDigits = 0
        df.maximumFractionDigits = tempDecimalPoints
        return df.format(this)
    }

    /**
     * @return: 1.100000 -> 1.1, 1.3489 -> 1.34
     */
    fun Double.uptoFixDecimalIfDecimalValueIsZero(decimalPoints: Int = 2): String {
        var tempDecimalPoints = decimalPoints

        if (tempDecimalPoints < 1) {
            tempDecimalPoints = 1
            return this.toInt().toString()
        }

        var decimalPointStr = ""
        for (i in 0 until tempDecimalPoints)
            decimalPointStr += "#"

        val df = DecimalFormat("#.$decimalPointStr")
        df.minimumFractionDigits = 0
        df.maximumFractionDigits = tempDecimalPoints
        return df.format(this)
    }

    fun String?.isInt(): Boolean {
        return try {
            this.toString().toInt()
            true
        } catch (e: Exception) {
            false
        }
    }

    fun ordinal(number: Int): String {
        val suffixes = arrayOf("th", "st", "nd", "rd", "th", "th", "th", "th", "th", "th")
        return when (number % 100) {
            11, 12, 13 -> number.toString() + "th"
            else -> "$number${suffixes[number % 10]}"
        }
    }

    /**
     * This will convert Long to Int, it the value exceeds Int.MAX_VALUE, it will return Int.MAX_VALUE
     */
    fun Long.toMaxInt(): Int {
        return if (this > Int.MAX_VALUE) {
            Int.MAX_VALUE
        } else {
            this.toInt()
        }
    }
}
