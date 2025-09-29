# Stage 1: Build
FROM gradle:8.14.3-jdk17 AS build
WORKDIR /tutorly-backend

# Copy Gradle wrapper and config for caching
COPY gradle gradle
COPY gradlew .
COPY build.gradle .
COPY settings.gradle .

# Download dependencies
RUN ./gradlew build -x test --no-daemon

# Copy source code and assemble JAR
COPY src src
RUN ./gradlew assemble --no-daemon

# Stage 2: Run
FROM openjdk:17-jdk-slim
WORKDIR /tutorly-backend

COPY --from=build /tutorly-backend/build/libs/*.jar app.jar
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
