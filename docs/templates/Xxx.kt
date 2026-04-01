package com.anonymouth.domain.xxx

import com.anonymouth.common.entity.BaseEntity
import jakarta.persistence.*
import org.hibernate.annotations.SQLRestriction

@Entity
@Table(name = "xxxs")
@SQLRestriction("deleted_at is null")
class Xxx(
    @Column(nullable = false)
    var fieldName: String,
) : BaseEntity() {

    fun update(newFieldName: String) {
        fieldName = newFieldName
    }

    companion object {
        fun create(fieldName: String): Xxx = Xxx(fieldName = fieldName)
    }
}
