# Layer Convention

DDD 4-Layered Architecture 각 레이어의 클래스 형식 기준.
boilerplate template은 `docs/templates/` 참고.

---

## 네이밍 컨벤션

### 클래스명

| 분류 | 패턴 | 예시 |
|------|------|------|
| Controller | `{Domain}Controller` | `PostController` |
| Create Request | `Create{Domain}Request` | `CreatePostRequest` |
| Update Request | `Update{Domain}Request` | `UpdatePostRequest` |
| 단건 Response | `{Domain}Response` | `PostResponse` |
| 생성 Response | `Create{Domain}Response` | `CreatePostResponse` |
| UseCase | `{Domain}UseCase` | `PostUseCase` |
| Entity | `{Domain}` | `Post` |
| Repository 인터페이스 | `{Domain}Repository` | `PostRepository` |
| JPA Store (내부) | `{Domain}JpaStore` | `PostJpaStore` |
| Repository 구현체 | `{Domain}JpaRepository` | `PostJpaRepository` |

### 패키지명

| 레이어 | 패턴 | 예시 |
|--------|------|------|
| Presentation | `presentation.{domain}` | `presentation.post` |
| Application | `application.{domain}` | `application.post` |
| Domain | `domain.{domain}` | `domain.post` |
| Infrastructure | `infrastructure.persistence.{domain}` | `infrastructure.persistence.post` |

- `{domain}`: 소문자 단수 (`post`, `vote`, `report`, `ranking`)

### DB 테이블명

- `@Table(name = "{domain}s")` — 소문자 복수형
- 예: `posts`, `votes`, `reports`

---

## 레이어별 핵심 규칙

### Presentation (Controller + DTO)

- 반환 타입: 항상 `ResponseEntity<ApiResponse<T>>`
- 생성 API: `HttpStatus.CREATED`
- 비즈니스 로직 없음 — UseCase 위임만
- Request 필드 어노테이션: `@field:` 접두사 필수 (Kotlin 프로퍼티 타겟)
- Response 변환: `companion object { fun from(entity) }` 패턴

### Application (UseCase)

* 클래스 레벨에 `@Transactional` 관련 어노테이션 금지*

- 클래스 레벨: `@Service`
- 조회 메서드: `@Transactional(readOnly = true)` 개별 적용
- 엔티티 조회 실패 시: `?: throw BusinessException(ErrorCode.XXX_NOT_FOUND)`
- 트랜잭션 경계 담당 — 도메인 로직은 Entity로 위임

### Domain (Entity + Repository Interface)

- `BaseEntity()` 상속 필수
- `@SQLRestriction("deleted_at is null")` 필수
- 상태 변경: 메서드로 캡슐화, 가변 필드는 `private set`
- 생성: `companion object { fun create(...) }` 팩토리 메서드
- Repository 인터페이스: 순수 Kotlin — Spring/JPA 의존 없음

### Infrastructure (Repository 구현체)

* JPA 사용하는 경우
- `{Domain}Repository` (Spring Data 내부 인터페이스) + `{Domain}JpaRepository` (도메인 인터페이스 구현 클래스) 쌍으로 생성
- `XxxJpaRepository`가 도메인 `XxxRepository` 인터페이스를 구현

---

## 파일 목록

```
docs/templates/
├── XxxController.kt          # Presentation - Controller
├── CreateXxxRequest.kt       # Presentation - 생성 요청 DTO
├── UpdateXxxRequest.kt       # Presentation - 수정 요청 DTO
├── XxxResponse.kt            # Presentation - 응답 DTO (단건 + 생성)
├── XxxUseCase.kt             # Application - UseCase
├── Xxx.kt                    # Domain - Entity
├── XxxRepository.kt          # Domain - Repository 인터페이스
└── XxxJpaRepository.kt       # Infrastructure - Repository 구현체 
```
