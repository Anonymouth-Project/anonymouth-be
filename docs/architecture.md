# Architecture

## 모듈 구조

**Single Module** — MVP 규모에 적합, 추후 필요 시 Multi Module 전환 가능.

## 레이어 구조

**DDD 4-Layered Architecture**

의존성 방향: `presentation → application → domain ← infrastructure`

| 레이어 | 책임 |
|--------|------|
| Presentation | HTTP 요청/응답, 입력 유효성 검사 |
| Application | 유스케이스 실행, 트랜잭션 경계 |
| Domain | 비즈니스 규칙, Entity, Repository 인터페이스 (순수 Kotlin, 프레임워크 의존 없음) |
| Infrastructure | JPA 구현체, Redis, 외부 API 연동 |

## 패키지 구조

```
com.anonymouth
├── presentation/          # Controller, Request/Response DTO
│   ├── post/
│   ├── vote/
│   ├── ranking/
│   ├── report/
│   └── auth/
├── application/           # UseCase / ApplicationService
│   ├── post/
│   ├── vote/
│   ├── ranking/
│   └── report/
├── domain/                # Entity, Value Object, Repository Interface, Domain Service
│   ├── post/
│   ├── vote/
│   ├── ranking/
│   └── report/
├── infrastructure/        # Repository 구현체, Redis, 외부 연동
│   ├── persistence/
│   │   ├── post/
│   │   └── vote/
│   ├── redis/
│   └── external/
│       └── kakao/
└── common/                # Exception, Config, Util
    ├── exception/
    ├── config/
    └── util/
```

## 기술 스택

| 분류 | 기술 |
|------|------|
| 언어 | Kotlin 2.1 |
| 프레임워크 | Spring Boot 3.4.4 |
| 빌드 | Gradle 8.11.1 (Kotlin DSL) |
| JVM | Java 21 |
| DB | MySQL |
| 캐시 | Redis |
| 배포 | AWS EC2 t2.micro (추후) |
