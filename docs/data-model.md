# Data Model 설계 지침

## PK 전략 — TSID

UUID 대신 **TSID(Time-Sorted ID)** 사용.

| 항목 | UUID | TSID |
|------|------|------|
| 크기 | 128bit (문자열 36자) | 64bit Long |
| 정렬 | 불가 (v4 기준) | 시간순 정렬 가능 |
| DB 인덱스 | 비효율 (랜덤) | 효율 (단조 증가) |
| 가독성 | 낮음 | 높음 (13자 문자열) |

### 라이브러리
```kotlin
// build.gradle.kts
implementation("io.hypersistence:hypersistence-utils-hibernate-63:3.9.0")
```

### Entity 적용
```kotlin
@Id
@GeneratedValue(strategy = GenerationType.AUTO, generator = "tsid")
@GenericGenerator(name = "tsid", type = TsidGenerator::class)
val id: Long = 0
```

---

## Soft Delete

모든 삭제는 물리 삭제 대신 **soft delete** 적용.

- `BaseEntity`에 `deletedAt: LocalDateTime?` 필드 포함
- `@SQLRestriction("deleted_at is null")` 으로 조회 시 자동 필터링
- 실제 삭제 필요 시 별도 배치 또는 관리자 기능으로 처리

### Entity 적용
```kotlin
@Entity
@SQLRestriction("deleted_at is null")
class Post : BaseEntity()
```

### 삭제 처리
```kotlin
fun delete() {
    this.deletedAt = LocalDateTime.now()
}
```

---

## BaseEntity 구성 요약

| 필드 | 타입 | 설명 |
|------|------|------|
| `id` | `Long` | TSID 기반 PK |
| `createdAt` | `LocalDateTime` | 생성 시각 (JPA Auditing) |
| `updatedAt` | `LocalDateTime` | 수정 시각 (JPA Auditing) |
| `deletedAt` | `LocalDateTime?` | soft delete 시각 (null = 미삭제) |
