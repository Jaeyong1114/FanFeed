# FanFeed

좋아하는 인물(선수, 연예인, 유튜버)을 등록하면 그 인물의 뉴스를 모아 보여주고, 유튜브 채널을 연결하면 최신 영상도 함께 보여주는 Android 앱입니다.
채널 연결은 선택 사항이며, 연결하지 않은 인물은 뉴스만 보여줍니다. 영상을 누르면 유튜브 앱으로 열립니다.

현재 1차 버전을 개발하고 있으며, 유튜브 기능은 2차 버전에서 추가할 예정입니다.

## 기술

- Kotlin, Coroutine/Flow
- Jetpack Compose(Material 3), Navigation Compose, Coil
- MVVM, Hilt
- Retrofit, OkHttp, kotlinx.serialization
- Room

사용 API: 한국어 위키백과 REST API, 네이버 API HUB 뉴스 검색, YouTube Data API v3(2차)

## 진행 상황

### 1차 버전

- [x] 뼈대(Hilt, 화면 이동)
- [ ] 인물 검색
- [ ] 즐겨찾기와 직접 등록
- [ ] 뉴스 연동과 캐시
- [ ] 홈 피드
- [ ] 기사 보기
- [ ] 오프라인과 에러 처리
- [ ] ViewModel, Repository 테스트
- [ ] API 키 없이 실행되는 데모 모드

### 2차 버전

- [ ] 인물별 피드
- [ ] 유튜브 채널 연결(선택)과 최신 영상
- [ ] 별칭(예: 이말년=침착맨)
- [ ] 새 기사 알림
- [ ] 리컴포지션 측정과 개선
