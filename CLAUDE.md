# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## 프로젝트 개요
MyBatis 실전 연습을 위한 Spring Boot 기반 학습 프로젝트. 현업에서 자주 사용되는 MyBatis 패턴 (동적 쿼리, 레거시 조인, 배치 처리)을 실습할 수 있도록 설계됨.

## 빌드 및 실행 명령어

### 애플리케이션 실행
```bash
# Gradle 빌드
./gradlew build

# Spring Boot 애플리케이션 실행
./gradlew bootRun
```

### 테스트 실행
```bash
# 전체 테스트 실행
./gradlew test

# 특정 테스트 클래스 실행
./gradlew test --tests "com.example.practice.*"
```

### 데이터베이스 접근
- H2 Console: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:practicedb`
- Username: `sa`
- Password: (없음)

## 아키텍처

### 레이어 구조
이 프로젝트는 전통적인 3-tier 아키텍처를 따름:

1. **Controller Layer** (`com.example.practice.controller`)
   - REST API 엔드포인트 정의
   - HTTP 요청/응답 처리
   - 예: `EmployeeController`, `AdvancedController`, `BatchController`

2. **Service Layer** (`com.example.practice.service`)
   - 비즈니스 로직 처리
   - 트랜잭션 관리
   - Mapper 호출 및 조율

3. **Mapper Layer** (`com.example.practice.mapper`)
   - MyBatis 인터페이스 정의
   - SQL 매핑 선언
   - 대응하는 XML: `src/main/resources/mapper/*.xml`

4. **Model Layer** (`com.example.practice.model`)
   - Domain 객체: `Employee`, `Department`, `Project`
   - DTO 객체: `EmployeeDetail`, `DepartmentSummary`

### MyBatis XML Mapper 구조
프로젝트의 핵심은 XML Mapper 파일에 있음. 각 파일은 특정 학습 목적을 가짐:

1. **EmployeeMapper.xml** - 기본 CRUD 및 동적 쿼리
   - `<if>`, `<where>`, `<set>` 태그 사용법
   - 단순 조건 분기 처리

2. **AdvancedMapper.xml** - 고급 쿼리 패턴
   - **Implicit Join** (Mg1515 스타일): Oracle 레거시 조인 방식 (`FROM A, B WHERE A.ID = B.ID`)
   - **Explicit JOIN** (Ac1572 스타일): 명시적 LEFT JOIN과 Flat DTO 매핑
   - **Choose/When/Otherwise** (Ac152 스타일): Switch-Case 형태의 동적 쿼리
   - **Aggregation** (Mg1412 스타일): GROUP BY + CASE WHEN을 사용한 집계 및 범주화

3. **BatchMapper.xml** - 대량 데이터 처리
   - `<foreach>` 태그를 활용한 Bulk Insert/Delete
   - `WHERE IN` 절 동적 생성

### 데이터베이스 스키마
4개의 주요 테이블 (`schema.sql`):
- `employee` - 직원 정보 (id, name, department_id, role, salary, hire_date)
- `department` - 부서 정보 (id, dept_name, location)
- `project` - 프로젝트 정보 (id, proj_name, status, budget)
- `project_assignment` - 프로젝트 할당 (emp_id, proj_id, role)

## MyBatis 설정 특이사항

### application.yml 주요 설정
- `mybatis.mapper-locations: classpath:mapper/*.xml` - 모든 XML 매퍼는 `src/main/resources/mapper/` 디렉토리에 위치
- `mybatis.configuration.map-underscore-to-camel-case: true` - DB의 snake_case가 Java의 camelCase로 자동 변환
- `logging.level.com.example.practice.mapper: DEBUG` - 실행된 SQL 쿼리를 콘솔에 출력

### Mapper 인터페이스와 XML 매핑 규칙
- Java 인터페이스의 패키지 경로: `com.example.practice.mapper.EmployeeMapper`
- XML의 namespace: 반드시 인터페이스의 Full Qualified Name과 일치해야 함
- 메서드명과 `<select>`/`<insert>` 등의 `id` 속성이 정확히 매칭되어야 함

## 코드 수정 시 주의사항

### Mapper 인터페이스 추가/수정 시
1. `src/main/java/com/example/practice/mapper/` 에 인터페이스 생성
2. `src/main/resources/mapper/` 에 동일한 이름의 XML 파일 생성
3. XML의 `namespace`가 인터페이스의 Full Qualified Name과 일치하는지 확인
4. 메서드명과 XML의 `id`가 정확히 일치하는지 확인

### ResultMap 작성 시
- 기본 Entity 매핑: snake_case → camelCase 자동 변환이 활성화되어 있으므로 간단한 매핑은 `resultType` 사용 가능
- 복잡한 조인 결과: `<resultMap>`을 명시적으로 정의하여 Flat DTO에 매핑 (이 프로젝트는 성능을 위해 `<collection>`, `<association>` 대신 평면 구조 선호)

### 동적 쿼리 작성 팁
- `<where>` 태그는 자동으로 첫 번째 `AND`/`OR`를 제거
- `<set>` 태그는 자동으로 마지막 콤마를 제거
- XML에서 `<`, `>` 사용 시 `&lt;`, `&gt;`로 이스케이프 필요
- `<foreach>` 사용 시 `collection`, `item`, `separator` 속성 필수

### 레거시 패턴 참조
코드베이스는 실제 엔터프라이즈 환경의 레거시 코드 패턴을 시뮬레이션:
- **Mg1515**: Implicit Join 패턴
- **Ac1572**: Explicit JOIN + Flat DTO 매핑
- **Ac152**: 복잡한 동적 쿼리 (Choose/When)
- **Mg1412**: SQL 레벨 집계 및 CASE WHEN 로직

이 패턴명들은 XML 주석에 명시되어 있으며, 실무에서 유사한 코드를 만날 때 참고할 수 있음.
