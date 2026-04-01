package com.anonymouth.application.xxx

import com.anonymouth.common.exception.BusinessException
import com.anonymouth.common.exception.ErrorCode
import com.anonymouth.domain.xxx.Xxx
import com.anonymouth.domain.xxx.XxxRepository
import com.anonymouth.presentation.xxx.CreateXxxRequest
import com.anonymouth.presentation.xxx.CreateXxxResponse
import com.anonymouth.presentation.xxx.UpdateXxxRequest
import com.anonymouth.presentation.xxx.XxxResponse
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class XxxUseCase(
    private val xxxRepository: XxxRepository,
) {
    fun create(request: CreateXxxRequest): CreateXxxResponse {
        val xxx = Xxx.create(request.fieldName)
        val saved = xxxRepository.save(xxx)
        return CreateXxxResponse(id = saved.id)
    }

    @Transactional(readOnly = true)
    fun get(id: Long): XxxResponse {
        val xxx = xxxRepository.findById(id)
            ?: throw BusinessException(ErrorCode.XXX_NOT_FOUND)
        return XxxResponse.from(xxx)
    }

    fun update(id: Long, request: UpdateXxxRequest) {
        val xxx = xxxRepository.findById(id)
            ?: throw BusinessException(ErrorCode.XXX_NOT_FOUND)
        xxx.update(request.fieldName)
    }

    fun delete(id: Long) {
        val xxx = xxxRepository.findById(id)
            ?: throw BusinessException(ErrorCode.XXX_NOT_FOUND)
        xxx.delete()
    }
}
