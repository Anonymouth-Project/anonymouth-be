# Data Design

## DB 스키마 (MVP)

```sql
posts   : id, user_id, content, category, is_blinded, created_at
votes   : id, post_id, type(AGREE/DISAGREE), user_id(nullable), ip_hash, created_at
reports : id, post_id, reporter_id, reason, created_at
```

## Redis 키 설계

| 키 패턴 | 용도 | TTL |
|---------|------|-----|
| `ranking:today` | 실시간 랭킹 ZSET | 자정 초기화 |
| `vote:post:{id}:{ip_hash}` | IP 중복 투표 방지 | 24시간 |
| `post_count:{user_id}` | 하루 3개 작성 제한 | 자정까지 |
