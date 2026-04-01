package com.anonymouth.domain.xxx

interface XxxRepository {
    fun save(xxx: Xxx): Xxx
    fun findById(id: Long): Xxx?
}
