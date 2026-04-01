package com.anonymouth.infrastructure.persistence.xxx

import com.anonymouth.domain.xxx.Xxx
import com.anonymouth.domain.xxx.XxxRepository
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

interface XxxJpaStore : JpaRepository<Xxx, Long>

@Repository
class XxxJpaRepository(
    private val store: XxxJpaStore,
) : XxxRepository {

    override fun save(xxx: Xxx): Xxx =
        store.save(xxx)

    override fun findById(id: Long): Xxx? =
        store.findById(id).orElse(null)
}
