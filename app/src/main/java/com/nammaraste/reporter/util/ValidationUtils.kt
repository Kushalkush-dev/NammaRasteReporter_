package com.nammaraste.reporter.util

object ValidationUtils {

    private const val MIN_NAME_LENGTH = 2
    private const val MAX_NAME_LENGTH = 50
    private const val TICKET_ID_PATTERN = "^NR-\\d{8}-[A-Z0-9]{6}$"

    fun validateUserName(name: String): ValidationResult {
        return when {
            name.isBlank() -> ValidationResult.Invalid("Name cannot be empty")
            name.length < MIN_NAME_LENGTH -> ValidationResult.Invalid("Name must be at least $MIN_NAME_LENGTH characters")
            name.length > MAX_NAME_LENGTH -> ValidationResult.Invalid("Name must not exceed $MAX_NAME_LENGTH characters")
            name.any { it.isDigit() } -> ValidationResult.Invalid("Name cannot contain numbers")
            name.any { it in "!@#$%^&*()_+={}[]|\\:;\"'<>,?/" } -> ValidationResult.Invalid("Name cannot contain special characters")
            else -> ValidationResult.Valid
        }
    }

    fun validateTicketId(ticketId: String): ValidationResult {
        return when {
            ticketId.isBlank() -> ValidationResult.Invalid("Ticket ID cannot be empty")
            !ticketId.matches(Regex(TICKET_ID_PATTERN)) -> ValidationResult.Invalid("Invalid Ticket ID format. Expected: NR-YYYYMMDD-XXXXXX")
            else -> ValidationResult.Valid
        }
    }

    fun validateDescription(description: String, maxLength: Int = 500): ValidationResult {
        return when {
            description.length > maxLength -> ValidationResult.Invalid("Description must not exceed $maxLength characters")
            else -> ValidationResult.Valid
        }
    }
}

sealed class ValidationResult {
    data object Valid : ValidationResult()
    data class Invalid(val message: String) : ValidationResult()

    val isValid: Boolean get() = this is Valid
    val errorMessage: String? get() = (this as? Invalid)?.message
}