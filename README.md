# MyBatis 실전 연습 가이드 (Enterprise ERP 패턴 심화)

이 프로젝트는 현업에서 자주 사용되는 MyBatis의 핵심 패턴들을 직접 실행하고 분석하며 체득할 수 있도록 설계된 **Self-Study Lab**입니다. 단순한 CRUD를 넘어, 레거시 조인, 동적 쿼리, 대량 데이터 처리를 집중적으로 연습합니다.

## 📋 목차
- [선행 지식](#선행-지식)
- [프로젝트 시작하기](#1-프로젝트-시작하기)
- [연습 시나리오](#2-연습-시나리오-및-api-가이드)
- [핵심 파일 위치](#3-핵심-파일-위치)
- [트러블슈팅](#4-트러블슈팅)
- [더 깊이 공부하기](#5-더-깊이-공부하고-싶다면-advanced-topics)

## 선행 지식
이 프로젝트를 시작하기 전에 다음 내용을 알고 있으면 좋습니다:
- ✅ Java 기본 문법
- ✅ Spring Boot 기초 (또는 Spring Framework 기본 개념)
- ✅ SQL 기본 문법 (SELECT, JOIN, WHERE)
- ⭐ MyBatis 사전 지식은 **필요 없습니다** (이 프로젝트로 배우면 됩니다)

## 1. 프로젝트 시작하기

### 1.1 환경 요구사항
*   **Java**: 17 이상
*   **DB**: H2 In-Memory (별도 설치 불필요)
*   **빌드 도구**: Gradle (Wrapper 포함, 별도 설치 불필요)

### 1.2 프로젝트 실행

#### 방법 1: Gradle 명령어 사용 (권장)
```bash
# 1. 의존성 설치 및 빌드
./gradlew build

# 2. 애플리케이션 실행
./gradlew bootRun
```

#### 방법 2: IDE에서 실행
1. `src/main/java/com/example/practice/MyBatisPracticeApplication.java` 파일 열기
2. 파일 우클릭 → `Run 'MyBatisPracticeApplication'` 클릭

### 1.3 실행 확인
애플리케이션이 정상적으로 실행되면 다음과 같은 로그가 표시됩니다:
```
Started MyBatisPracticeApplication in X.XXX seconds
```

브라우저에서 확인:
*   **H2 Console**: http://localhost:8080/h2-console
    *   JDBC URL: `jdbc:h2:mem:practicedb`
    *   Username: `sa`
    *   Password: (빈칸)
*   **API 테스트**: http://localhost:8080/api/employees

### 1.4 API 테스트 도구

#### GET 요청 테스트
- **브라우저**: 주소창에 URL 입력
- **curl**: `curl http://localhost:8080/api/employees`

#### POST/DELETE 요청 테스트 (선택 필수)
다음 도구 중 하나를 사용하세요:
- **Postman** (추천, 초보자 친화적)
- **IntelliJ HTTP Client** (`.http` 파일 사용)
- **curl** 명령어

**curl 예시**:
```bash
# POST 요청
curl -X POST http://localhost:8080/api/batch/employees \
  -H "Content-Type: application/json" \
  -d '[{"name":"TestUser","departmentId":1,"role":"Dev","salary":50000,"hireDate":"2024-03-01"}]'

# DELETE 요청
curl -X DELETE "http://localhost:8080/api/batch/employees?ids=1,2"
```

---

## 2. 연습 시나리오 및 API 가이드

각 섹션은 **[목표] - [설명] - [테스트]** 로 구성되어 있습니다. README를 따라 순서대로 API를 호출해보고, 매칭되는 XML 파일(`src/main/resources/mapper/*.xml`)을 열어보며 학습하세요.

### Step 1: 기본기 다지기 - CRUD와 기초 동적 쿼리
> **목표**: `<select>`, `<insert>`, `<update>` 등의 기본 태그와 `<if>`를 이용한 단순 조건 분기 이해하기

*   **API 1: 전체 직원 조회**
    *   **학습 포인트**: 가장 기본적인 `resultMap` 매핑과 목록 조회
    *   **요청**: `GET http://localhost:8080/api/employees`
    *   **예상 응답**:
        ```json
        [
          {
            "id": 1,
            "name": "Alice",
            "departmentId": 1,
            "role": "Developer",
            "salary": 75000.00,
            "hireDate": "2023-01-15"
          },
          ...
        ]
        ```
    *   **학습 활동**: `EmployeeMapper.xml`의 `selectAll` 쿼리와 `EmployeeResultMap` 확인

*   **API 2: 조건부 검색 (Dynamic SQL Basic)**
    *   **학습 포인트**: `<if test="...">`를 사용하여 파라미터 존재 여부에 따라 `WHERE` 절을 동적으로 완성하는 법
    *   **현업 활용**: 검색 조건이 있거나 없을 때 하나의 쿼리로 처리할 때 필수
    *   **요청**:
        *   `GET http://localhost:8080/api/employees/search?department=Engineering` (부서로 검색)
        *   `GET http://localhost:8080/api/employees/search?role=Manager` (직책으로 검색)
    *   **학습 활동**: `EmployeeMapper.xml`의 `selectByCondition`에서 `<where>`와 `<if>` 태그 사용법 확인

---

### Step 2: 고급 매핑과 레거시 패턴 (AdvancedMapper.xml)
> **목표**: 기존 레거시 코드에서 보이는 복잡한 조인과 매핑 방식 익히기

*   **API 3: Implicit Join (Oracle Style)**
    *   **참고 코드**: `Mg1515.xml`
    *   **학습 포인트**: `FROM A, B WHERE A.ID = B.ID` 형태의 레거시 조인 문법 이해
    *   **요청**: `GET http://localhost:8080/api/advanced/employees/implicit-join`
    *   **예상 응답**: 직원 정보와 부서 정보가 합쳐진 Map 형태
    *   **학습 활동**: `AdvancedMapper.xml`의 `selectEmployeeWithDept`에서 콤마(,) 조인 방식 확인

*   **API 4: Explicit Join & DTO Mapping**
    *   **참고 코드**: `Ac1572.xml`
    *   **학습 포인트**:
        1.  `LEFT JOIN`을 명시적으로 사용
        2.  조인된 결과를 `EmployeeDetail`이라는 별도 DTO에 평탄화(Flatten)하여 매핑하는 `<resultMap>` 작성 기법
    *   **요청**: `GET http://localhost:8080/api/advanced/employees/details?minSalary=60000`
    *   **예상 응답**:
        ```json
        [
          {
            "id": 1,
            "name": "Alice",
            "role": "Developer",
            "salary": 75000.00,
            "deptName": "Engineering",
            "location": "Seoul"
          },
          ...
        ]
        ```
    *   **학습 활동**: `AdvancedMapper.xml`의 `selectEmployeeDetails`와 `EmployeeDetailMap` 확인

---

### Step 3: 복잡한 동적 쿼리와 로직 (AdvancedMapper.xml)
> **목표**: SQL 안에서 프로그래밍적 로직(분기, 집계)을 처리하는 테크닉

*   **API 5: Smart Search (Choose/When)**
    *   **참고 코드**: `Ac152.xml` 스타일
    *   **학습 포인트**: `<choose>`, `<when>`, `<otherwise>` (Java의 Switch-Case와 유사)를 사용한 배타적 조건 처리
    *   **현업 활용**: "검색 옵션" 드롭다운(제목만, 내용만, 작성자만 등) 구현 시 사용
    *   **요청**:
        *   `GET http://localhost:8080/api/advanced/projects/search?statusFilter=ACTIVE_ONLY` (활성 프로젝트만)
        *   `GET http://localhost:8080/api/advanced/projects/search?keyword=Web` (키워드 검색)
    *   **학습 활동**: `AdvancedMapper.xml`의 `searchProjects`에서 `<choose>` 분기 로직 확인

*   **API 6: 통계 및 집계 (Aggregation)**
    *   **참고 코드**: `Mg1412.xml`
    *   **학습 포인트**:
        1.  `GROUP BY` 절을 활용한 데이터 그룹핑
        2.  `CASE WHEN`을 사용하여 SQL 레벨에서 데이터 범주화 (예: 급여 등급 계산)
    *   **요청**: `GET http://localhost:8080/api/advanced/departments/summary`
    *   **예상 응답**:
        ```json
        [
          {
            "deptName": "Engineering",
            "employeeCount": 5,
            "totalSalary": 407000.00,
            "averageSalary": 81400.00,
            "salaryGrade": "High"
          },
          ...
        ]
        ```
    *   **학습 활동**: `AdvancedMapper.xml`의 `selectDeptSummary`에서 `GROUP BY`와 `CASE WHEN` 확인

---

### Step 4: 대량 데이터 처리 (BatchMapper.xml)
> **목표**: 반복문 `<foreach>`를 마스터하여 성능 이슈 해결하기

*   **API 7: 일괄 등록 (Bulk Insert)**
    *   **학습 포인트**: List 형태의 파라미터를 받아 `<foreach>`로 한 번의 `INSERT` 문으로 처리
    *   **현업 활용**: 엑셀 업로드 등으로 수백 건의 데이터를 한 번에 저장할 때 필수 (개별 Insert 대비 성능 월등)
    *   **요청**: `POST http://localhost:8080/api/batch/employees`
    *   **Body**:
        ```json
        [
          {"name": "BatchUser1", "departmentId": 1, "role": "Dev", "salary": 50000, "hireDate": "2024-03-01"},
          {"name": "BatchUser2", "departmentId": 2, "role": "HR", "salary": 45000, "hireDate": "2024-03-02"}
        ]
        ```
    *   **예상 응답**: `"2 employees inserted successfully"`
    *   **학습 활동**: `BatchMapper.xml`의 `insertEmployeesBatch`에서 `<foreach>` 태그 확인

*   **API 8: 일괄 삭제 (Bulk Delete)**
    *   **학습 포인트**: `WHERE id IN (...)` 구문을 동적으로 생성하여 다수 레코드 삭제
    *   **요청**: `DELETE http://localhost:8080/api/batch/employees?ids=1,2` (ID 1번과 2번 동시 삭제)
    *   **예상 응답**: `"2 employees deleted successfully"`
    *   **학습 활동**: `BatchMapper.xml`의 `deleteEmployeesBatch`에서 `WHERE IN` 절 동적 생성 확인

## 3. 핵심 파일 위치
이 프로젝트의 핵심은 **XML Mapper**에 있습니다. API를 호출해 본 뒤 반드시 아래 파일들을 정독해 주세요.

1.  **`src/main/resources/mapper/EmployeeMapper.xml`**: 기초 문법 (`<if>`, `<where>`)
2.  **`src/main/resources/mapper/AdvancedMapper.xml`**: 고급 쿼리 (`JOIN`, `<choose>`, `CASE WHEN`, `GROUP BY`)
3.  **`src/main/resources/mapper/BatchMapper.xml`**: 반복 로직 (`<foreach>` - Bulk Insert/Delete)

**추가 참고 파일**:
- **`src/main/resources/schema.sql`**: 데이터베이스 테이블 구조
- **`src/main/resources/data.sql`**: 샘플 데이터 (22명의 직원, 7개 부서, 10개 프로젝트)
- **`src/main/resources/application.yml`**: MyBatis 설정

---

## 4. 트러블슈팅

### 문제 1: 포트 8080이 이미 사용 중입니다
**증상**: `Port 8080 was already in use` 에러 발생

**해결 방법**:
```bash
# 방법 1: 다른 포트 사용
./gradlew bootRun --args='--server.port=8081'

# 방법 2: 8080 포트 사용 중인 프로세스 종료 (Windows)
netstat -ano | findstr :8080
taskkill /PID [프로세스번호] /F

# 방법 2: 8080 포트 사용 중인 프로세스 종료 (Mac/Linux)
lsof -i :8080
kill -9 [PID]
```

### 문제 2: Gradle 빌드 실패
**증상**: `BUILD FAILED` 메시지 표시

**해결 방법**:
```bash
# 캐시 정리 후 재빌드
./gradlew clean build

# Gradle Wrapper 권한 문제 (Mac/Linux)
chmod +x gradlew
```

### 문제 3: H2 Console에 접속이 안 됩니다
**증상**: H2 Console 페이지가 열리지 않거나 연결 실패

**체크리스트**:
1. ✅ 애플리케이션이 실행 중인가? (`Started MyBatisPracticeApplication` 로그 확인)
2. ✅ URL이 정확한가? `http://localhost:8080/h2-console`
3. ✅ JDBC URL: `jdbc:h2:mem:practicedb` (정확히 입력)
4. ✅ Username: `sa` (소문자)
5. ✅ Password: 빈칸

### 문제 4: API 호출 시 404 Not Found
**증상**: `GET http://localhost:8080/api/employees` 호출 시 404 에러

**원인**: 애플리케이션이 완전히 시작되지 않음

**해결 방법**:
1. 콘솔에서 `Started MyBatisPracticeApplication` 메시지 확인
2. 로그에서 에러 메시지 확인
3. Java 17 이상 버전 사용 확인: `java -version`

### 문제 5: MyBatis 쿼리 실행 결과를 확인하고 싶습니다
**해결 방법**: 콘솔 로그 확인

`application.yml`에서 이미 설정되어 있습니다:
```yaml
logging:
  level:
    com.example.practice.mapper: DEBUG
```

애플리케이션 실행 중 모든 SQL 쿼리와 파라미터가 콘솔에 출력됩니다.

### 문제 6: POST 요청이 안 됩니다 (curl 사용 시)
**증상**: Windows에서 curl 명령어 실행 시 에러

**해결 방법**: Windows PowerShell에서는 따옴표를 다르게 처리합니다
```powershell
# PowerShell용
curl.exe -X POST http://localhost:8080/api/batch/employees `
  -H "Content-Type: application/json" `
  -d '[{\"name\":\"TestUser\",\"departmentId\":1,\"role\":\"Dev\",\"salary\":50000,\"hireDate\":\"2024-03-01\"}]'

# 또는 Postman 사용 권장
```

---

## 5. 더 깊이 공부하고 싶다면 (Advanced Topics)
이 프로젝트는 **실무 효율성**을 중시하는 패턴 위주로 구성되었습니다. MyBatis의 모든 기능을 마스터하고 싶다면 다음 내용을 추가로 학습해보세요.

1.  **Complex ResultMap (객체 연관관계 매핑)**
    *   **설명**: 현재 프로젝트는 `JOIN` 결과를 평평한(Flat) DTO에 담는 효율적인 방식을 사용합니다.
    *   **도전 과제**: `<collection>`(1:N)과 `<association>`(1:1) 태그를 사용하여, `Department` 객체 조회 시 그 안의 `employees` 리스트가 자동으로 채워지도록 설정해보세요.

2.  **Performance Tuning (N+1 문제)**
    *   **설명**: `<collection>`을 사용할 때 발생하는 N+1 쿼리 문제를 이해하고, `fetchType="lazy"`와 `select` 속성으로 해결하는 방법을 학습하세요.

3.  **MyBatis TypeHandlers**
    *   **설명**: DB의 `VARCHAR`(예: "Y", "N")를 Java의 `Boolean`이나 `Enum`으로 자동 변환해주는 커스텀 핸들러를 만들어보세요.

4.  **Plugins (Interceptors)**
    *   **설명**: 쿼리 실행 전후를 가로채서 로그를 남기거나, 공통 파라미터를 주입하는 고급 기술입니다. (예: 페이징 처리를 직접 구현)

---

## 📚 학습 순서 추천

1. **1일차**: 프로젝트 실행 및 Step 1 완료 (API 1-2)
2. **2일차**: Step 2 완료 (API 3-4) - 조인 패턴 이해
3. **3일차**: Step 3 완료 (API 5-6) - 동적 쿼리와 집계
4. **4일차**: Step 4 완료 (API 7-8) - 배치 처리
5. **5일차 이후**: XML 파일 정독 + Advanced Topics 도전

각 API를 호출한 후, **반드시 해당 XML 파일을 열어서 코드를 읽고 이해**하는 것이 핵심입니다!

---

## 💡 샘플 데이터 정보

현재 데이터베이스에는 다음과 같은 샘플 데이터가 포함되어 있습니다:
- **부서 (Department)**: 7개 (Engineering, HR, Sales, Marketing, Finance, R&D, Operations)
- **직원 (Employee)**: 22명 (급여: 55,000 ~ 150,000원)
- **프로젝트 (Project)**: 10개 (상태: ACTIVE, PLANNED, COMPLETED, CANCELLED)
- **프로젝트 할당 (Project Assignment)**: 24개

다양한 조건으로 쿼리를 실험해볼 수 있습니다!

---

## 🙋 질문이 있으신가요?

이 프로젝트는 학습용으로 설계되었습니다. 막히는 부분이 있다면:
1. 먼저 [트러블슈팅](#4-트러블슈팅) 섹션을 확인하세요
2. 콘솔 로그에서 실행된 SQL 쿼리를 확인하세요 (MyBatis DEBUG 로그 활성화됨)
3. H2 Console에서 직접 SQL을 실행해보며 데이터를 확인하세요
