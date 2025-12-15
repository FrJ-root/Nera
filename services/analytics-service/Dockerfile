# Stage 1 : Build
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /code
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn package -DskipTests

# Stage 2 : Runtime
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /code/target/quarkus-app/lib/ /app/lib/
COPY --from=build /code/target/quarkus-app/*.jar /app/
COPY --from=build /code/target/quarkus-app/app/ /app/app/
COPY --from=build /code/target/quarkus-app/quarkus/ /app/quarkus/
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "/app/quarkus-run.jar"]