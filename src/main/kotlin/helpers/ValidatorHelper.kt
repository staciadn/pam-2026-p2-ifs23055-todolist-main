package org.delcom.helpers

import org.delcom.data.AppException

class ValidatorHelper(private val data: Map<String, Any?>) {

    private val errors = mutableMapOf<String, String>()

    fun addError(field: String, error: String) {
        errors[field] = error
    }

    fun required(field: String, message: String? = null) {
        val value = data[field]
        if (value == null || (value is String && value.isBlank())) {
            addError(field, message ?: "$field is required")
        }
    }

    fun validate() {
        if (errors.isNotEmpty()) {
            throw AppException(400, errors)
        }
    }
}