# Imagen del backend de Trebol (SCRUM-14). Construcción en dos etapas.

# 1) Compilación con Maven y JDK 21
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -B -q dependency:go-offline
COPY src ./src
# Las pruebas se ejecutan fuera de Docker (./mvnw test); aquí solo se empaqueta.
RUN mvn -B -q -DskipTests package

# 2) Ejecución con un JRE 21 ligero y usuario sin privilegios
FROM eclipse-temurin:21-jre
WORKDIR /app
RUN useradd --system --uid 1001 trebol
COPY --from=build /app/target/trebol-backend-*.jar app.jar
USER trebol
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
