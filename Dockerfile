# 1. Schritt: App mit Maven bauen (erzeugt die JAR-Datei)
FROM maven:3-eclipse-temurin-25 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -q -DskipTests package

# 2. Schritt: nur die fertige JAR in ein schlankes Java-Image packen und starten
FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
