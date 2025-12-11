package com.example.budgetease.security

object PinValidationUtil {

    // Common weak PINs
    private val commonWeakPins = setOf(
        "0000", "1111", "2222", "3333", "4444",
        "5555", "6666", "7777", "8888", "9999",
        "1234", "4321", "1212", "1122", "9898", "7878"
    )

    /** Public validation function */
    fun isValid(pin: String): Boolean {
        return pin.length in 4..8 && // Valid length
                pin.all { it.isDigit() } && // Only digits
                !isAllSameDigits(pin) && // Not all same
                !isSimpleRepeatPattern(pin) && // Not repeating
                !isSequential(pin) && // Not sequential
                pin !in commonWeakPins // Not common weak
    }

    // All digits same
    /** Detect patterns like 1111, 7777 */
    private fun isAllSameDigits(pin: String): Boolean {
        return pin.toSet().size == 1
    }

    // Repeating pattern
    /** Detect patterns like 1212, 123123 */
    private fun isSimpleRepeatPattern(pin: String): Boolean {
        val half = pin.length / 2
        return if (pin.length % 2 == 0) {
            val firstHalf = pin.substring(0, half)
            val secondHalf = pin.substring(half)
            firstHalf == secondHalf
        } else {
            false
        }
    }

    // Sequential digits
    /** Detect sequences: 1234, 2345, 6789, 9876, 3210, etc. */
    private fun isSequential(pin: String): Boolean {
        val forward = "0123456789"
        val backward = forward.reversed()

        return forward.contains(pin) || backward.contains(pin)
    }
}