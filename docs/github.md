# GitHub 작업 지침

## 커밋 메시지

형식: `<type>: <subject>`

| type | 사용 시점 |
|------|----------|
| feat | 새 기능 추가 |
| fix | 버그 수정 |
| refactor | 기능 변경 없는 코드 개선 |
| chore | 빌드, 설정, 의존성 변경 |
| docs | 문서 수정 |
| test | 테스트 추가/수정 |

- subject는 50자 이내, 명령문 (한글 허용)
- `.env`, `*.secret` 등 민감 파일 절대 포함 금지
- `git add .` 대신 파일 명시적으로 stage

## 브랜치 전략

```
main
└── feat/{feature-id}-{짧은-설명}   예) feat/post-create
└── fix/{짧은-설명}                  예) fix/vote-duplicate
```

- 새 기능은 반드시 feature 브랜치에서 작업
- main 직접 push 금지 (초기 세팅 제외)
- force push 금지

## PR

- 제목: 커밋 메시지와 동일한 형식
- 본문: 변경 내용 요약 + 테스트 방법
- main 머지 전 self-review 필수
