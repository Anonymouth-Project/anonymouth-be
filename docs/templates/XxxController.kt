package com.anonymouth.presentation.xxx

import com.anonymouth.application.xxx.XxxUseCase
import com.anonymouth.common.response.ApiResponse
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/xxxs")
class XxxController(
    private val xxxUseCase: XxxUseCase,
) {
    @PostMapping
    fun create(
        @Valid @RequestBody request: CreateXxxRequest,
    ): ResponseEntity<ApiResponse<CreateXxxResponse>> {
        val response = xxxUseCase.create(request)
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(response))
    }

    @GetMapping("/{id}")
    fun get(
        @PathVariable id: Long,
    ): ResponseEntity<ApiResponse<XxxResponse>> {
        val response = xxxUseCase.get(id)
        return ResponseEntity.ok(ApiResponse.ok(response))
    }

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @Valid @RequestBody request: UpdateXxxRequest,
    ): ResponseEntity<ApiResponse<Nothing>> {
        xxxUseCase.update(id, request)
        return ResponseEntity.ok(ApiResponse.ok())
    }

    @DeleteMapping("/{id}")
    fun delete(
        @PathVariable id: Long,
    ): ResponseEntity<ApiResponse<Nothing>> {
        xxxUseCase.delete(id)
        return ResponseEntity.ok(ApiResponse.ok())
    }
}
