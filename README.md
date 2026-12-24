# ThorCar

국비지원 자바 풀스택 과정(아이티윌, 2021) 조별 과제로 만든 **전기차 렌터카 웹사이트**입니다.

## 기술

- Java, Spring Boot 2.5, MyBatis, Thymeleaf
- Oracle DB
- HTML, CSS, JavaScript

## 주요 화면

- 메인, 충전소 안내
- 고객센터, 문의(Q&A) 등록·조회

화면 템플릿은 `src/main/resources/templates/thorcar/`, 소스는 `src/main/java/com/spring/boot/`에 있습니다.

## 실행

1. Oracle DB를 준비하고 `src/main/resources/application.properties`와
   `src/main/java/com/spring/boot/util/DBConn.java`의 `CHANGE_ME`를 본인 계정으로 바꿉니다.
2. `./mvnw spring-boot:run` (Windows: `mvnw.cmd spring-boot:run`)
3. http://localhost:8080 에 접속합니다.

화면에 나오는 전화번호와 이메일은 예시 값으로 바꿔 두었습니다.
