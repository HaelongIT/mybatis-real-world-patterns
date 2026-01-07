# MyBatis Practice - Frontend

이 디렉터리는 `MyBatisPractice` 프로젝트의 프론트엔드 애플리케이션입니다. **React**와 **Vite**를 기반으로 구축되었으며, 백엔드 API와 상호작용하여 직원 관리 기능을 제공합니다.

## 🛠 기술 스택
- **Build Tool**: [Vite](https://vitejs.dev/)
- **Framework**: [React](https://react.dev/)
- **HTTP Client**: [Axios](https://axios-http.com/)
- **Routing**: [React Router DOM](https://reactrouter.com/) (설치됨, 현재 단일 페이지로 구성)
- **Styling**: Vanilla CSS (Modern Dark Theme, Glassmorphism)

---

## 🚀 시작하기

### 1. 전제 조건 (Prerequisites)
- [Node.js](https://nodejs.org/) (v18 이상 권장)
- ⚠️ **중요**: 백엔드 서버가 먼저 실행 중이어야 합니다!
  - 백엔드 실행: 프로젝트 루트에서 `./gradlew bootRun`
  - 백엔드 주소: `http://localhost:8080`
  - 백엔드가 실행되지 않으면 API 호출이 실패합니다.

### 2. 설치 (Installation)
프로젝트 루트에서 `frontend` 디렉터리로 이동 후 의존성을 설치합니다.

```bash
cd frontend
npm install
```

### 3. 환경 변수 설정 (선택사항)
기본적으로 백엔드 서버는 `http://localhost:8080`로 설정되어 있습니다.
다른 주소를 사용하려면 `.env.example`을 복사하여 `.env` 파일을 생성하고 수정하세요.

```bash
# .env.example 파일 복사
cp .env.example .env

# .env 파일에서 VITE_API_URL 설정 (필요시)
# VITE_API_URL=http://your-backend-url:8080
```

### 4. 개발 서버 실행 (Development)
로컬 개발 서버를 시작합니다.

```bash
npm run dev
```
- 실행 주소: `http://localhost:5173`
- **Proxy 설정**: `/api`로 시작하는 요청은 자동으로 백엔드(`http://localhost:8080`)로 포워딩됩니다. (`vite.config.js` 참조)

### 5. 프로덕션 빌드 (Build)
배포를 위한 정적 파일을 생성합니다.

```bash
npm run build
```
- 빌드 결과물은 `dist/` 디렉터리에 생성됩니다.

---

## 📂 프로젝트 구조

```
frontend/
├── public/              # 정적 에셋
├── src/
│   ├── components/      # React 컴포넌트
│   │   ├── EmployeeList.jsx   # 직원 목록 조회 테이블
│   │   └── EmployeeSearch.jsx # 동적 검색 폼
│   ├── App.jsx          # 메인 앱 컴포넌트
│   ├── index.css        # 전역 스타일 (Dark Theme)
│   └── main.jsx         # 진입점
├── vite.config.js       # Vite 설정 (Proxy 포함)
└── package.json         # 의존성 및 스크립트
```

## 🎨 주요 기능
1.  **직원 목록 조회**: 전체 직원의 정보를 테이블 형태로 조회합니다.
2.  **동적 검색**: 부서명(Department) 또는 직책(Role)으로 직원을 검색합니다. (MyBatis의 Dynamic SQL 테스트 용도)
