# Stage 1: Build
FROM gradle:8.14.3-jdk17 AS build
WORKDIR /tutorly-backend

# Copy Gradle wrapper and config for caching
COPY gradle gradle
COPY gradlew .
RUN chmod +x ./gradlew
COPY build.gradle .
COPY settings.gradle .

# Copy source code and assemble JAR
COPY src src

# Download dependencies
RUN ./gradlew build -x test --no-daemon

# Stage 2: Run
FROM eclipse-temurin:17-jdk-jammy
WORKDIR /tutorly-backend

COPY --from=build /tutorly-backend/build/libs/*.jar app.jar
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
