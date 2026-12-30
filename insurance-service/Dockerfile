FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

COPY pom.xml .
RUN mvn -q dependency:go-offline

COPY src ./src
RUN mvn -q clean package -DskipTests

FROM eclipse-temurin:21-jre
WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

ARG INSURANCE_SERVICE_PORT=8082
EXPOSE ${INSURANCE_SERVICE_PORT}
ENTRYPOINT ["java", "-jar", "app.jar"]