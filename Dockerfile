# Dockerfile
# Stage 1: Build with pre-installed Gradle
FROM gradle:8.14.3-jdk17 AS builder
WORKDIR /app
COPY . .
# Use GRADLE, not ./gradlew (no download needed)
RUN gradle build -x test

# Stage 2: Runtime
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=builder /app/build/libs/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]