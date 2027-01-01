FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

COPY pom.xml .
RUN mvn -q dependency:go-offline

COPY src ./src
RUN mvn -q clean package -DskipTests

# --- etap 2: uruchomienie ---
FROM eclipse-temurin:21-jre
WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

ARG SOAP_SERVICE_PORT
EXPOSE ${SOAP_SERVICE_PORT}
ENTRYPOINT ["java", "-jar", "app.jar"]