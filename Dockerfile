# syntax=docker/dockerfile:1

# ---- Build stage ----
FROM gradle:8.10.2-jdk21 AS builder
WORKDIR /home/gradle/src
COPY . .
RUN gradle bootJar --no-daemon

# ---- Runtime stage ----
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=builder /home/gradle/src/build/libs/*.jar /app/app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
