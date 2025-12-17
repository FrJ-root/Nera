# =========================
# Stage 1: Build
# =========================
FROM maven:3.9.6-eclipse-temurin-17 AS build

WORKDIR /app

# Copy pom.xml and download dependencies
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source code
COPY src ./src

# Build uber-jar (single runnable jar)
RUN mvn clean package -DskipTests -Dquarkus.package.type=uber-jar

# List generated files for debugging
RUN echo "=== Generated JARs ===" && ls -lah /app/target/*.jar

# =========================
# Stage 2: Runtime
# =========================
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Install openssl and bash
RUN apk add --no-cache openssl bash

# Copy the uber-jar (should be named *-runner.jar for uber-jar type)
COPY --from=build /app/target/*-runner.jar /app/app.jar

# Expose port
EXPOSE 8080

# Generate JWT keys if missing, then run the app
CMD ["bash", "-c", "\
  if [ ! -f /app/privateKey.pem ]; then \
    echo 'Generating JWT keys for development...' && \
    openssl genrsa -out /app/privateKey.pem 2048 && \
    openssl rsa -in /app/privateKey.pem -pubout -out /app/publicKey.pem && \
    echo 'JWT keys generated'; \
  fi && \
  java -jar /app/app.jar \
"]