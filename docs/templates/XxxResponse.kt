package com.anonymouth.presentation.xxx

import com.anonymouth.domain.xxx.Xxx
import java.time.LocalDateTime

data class XxxResponse(
    val id: Long,
    val fieldName: String,
    val createdAt: LocalDateTime,
) {
    companion object {
        fun from(xxx: Xxx): XxxResponse = XxxResponse(
            id = xxx.id,
            fieldName = xxx.fieldName,
            createdAt = xxx.createdAt,
        )
    }
}

data class CreateXxxResponse(
    val id: Long,
)
