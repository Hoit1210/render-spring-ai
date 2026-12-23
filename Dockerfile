# Stage 1: Build
FROM gradle:8.14.6-jdk21 AS builder
USER root
WORKDIR /app

COPY build.gradle settings.gradle ./
COPY src ./src
RUN gradle --no-daemon clean test bootJar

# Stage 2: Runtime
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=builder /app/build/libs/app.jar /app/app.jar

ENV PORT=10000
EXPOSE 10000
USER 10001:10001

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
