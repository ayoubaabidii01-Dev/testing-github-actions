# Build stage
FROM gradle:8.12.1-jdk23 AS build
WORKDIR /app
COPY settings.gradle build.gradle ./
COPY src/main ./src/main
RUN gradle installDist --no-daemon

# Runtime stage
FROM eclipse-temurin:23-jre
WORKDIR /app
COPY --from=build /app/build/install/java-app ./
ENTRYPOINT ["bin/java-app"]
