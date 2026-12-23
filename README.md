# render-spring-ai

Spring Boot 4와 Thymeleaf를 사용한 Render 배포 실습 프로젝트입니다.
`GET /`에 접속하면 `Hello Render!` 페이지를 반환합니다.

## 기술 스택

- Java 21
- Spring Boot 4.0.10
- Spring MVC / Thymeleaf
- Gradle 8.14 이상 (Groovy DSL)
- Docker Multi-stage Build

## Render 배포

Render에서 **New → Web Service**를 선택하고 이 GitHub 저장소를 연결합니다.

| 항목 | 설정 |
| --- | --- |
| Branch | main |
| Language / Runtime | Docker |
| Root Directory | 비워 두기 |
| Dockerfile Path | ./Dockerfile |
| Health Check Path | / |

Docker Command는 비워 두면 Dockerfile에 정의된 명령으로 실행됩니다.
Render가 제공하는 `PORT` 환경변수를 사용하므로 별도 포트 설정은 필요하지 않습니다.
GitHub Actions 워크플로우 없이 Render가 직접 Dockerfile을 빌드합니다.

## 로컬 실행

Docker:

```bash
docker build -t render-spring-ai .
docker run --rm -p 10000:10000 render-spring-ai
```

브라우저에서 http://localhost:10000 에 접속합니다.

Java 21 및 Gradle 8.14 이상이 설치되어 있다면 Docker 없이 실행할 수도 있습니다.

```bash
gradle bootRun
gradle test
```

기본 로컬 포트는 8080입니다.
