package com.anonymouth.common.exception

import org.springframework.http.HttpStatus
import org.springframework.http.HttpStatus.BAD_REQUEST
import org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR
import org.springframework.http.HttpStatus.NOT_FOUND

enum class ErrorCode(val status: HttpStatus, val message: String) {
    // Post
    POST_NOT_FOUND(NOT_FOUND, "글을 찾을 수 없습니다"),
    POST_LIMIT_EXCEEDED(BAD_REQUEST, "하루 3개까지 작성 가능합니다"),
    POST_MODIFY_NOT_ALLOWED(BAD_REQUEST, "투표가 있는 글은 수정/삭제할 수 없습니다"),

    // Vote
    SELF_VOTE_NOT_ALLOWED(BAD_REQUEST, "본인 글에는 투표할 수 없습니다"),
    DUPLICATE_VOTE(BAD_REQUEST, "이미 투표한 글입니다"),

    // Report
    DUPLICATE_REPORT(BAD_REQUEST, "이미 신고한 글입니다"),

    // Common
    INVALID_INPUT(BAD_REQUEST, "잘못된 입력입니다"),
    INTERNAL_ERROR(INTERNAL_SERVER_ERROR, "서버 오류가 발생했습니다"),
}
