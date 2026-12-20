# ---------- Builder : compile le projet avec Maven ----------
FROM maven:3.9-eclipse-temurin-17 AS builder
WORKDIR /app
COPY pom.xml .
RUN mvn -q -DskipTests dependency:go-offline
COPY src ./src
RUN mvn -q -DskipTests clean package

# ---------- Runtime : exécute uniquement le JAR ----------
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=builder /app/target/*.jar gateway-service.jar
EXPOSE 8888
ENTRYPOINT ["java", "-jar", "/app/gateway-service.jar"]
