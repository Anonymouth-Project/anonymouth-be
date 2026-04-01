package com.anonymouth.presentation.xxx

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class CreateXxxRequest(
    @field:NotBlank
    @field:Size(min = 1, max = 100)
    val fieldName: String,
)
