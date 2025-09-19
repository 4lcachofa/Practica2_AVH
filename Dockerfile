# syntax=docker/dockerfile:1
FROM eclipse-temurin:17-jdk AS build
WORKDIR /app

# Copia primero el wrapper y el POM para cachear dependencias
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./

# 🔧 Dar permisos y convertir CRLF -> LF por si el repo se tocó en Windows
RUN chmod +x mvnw && sed -i 's/\r$//' mvnw

# Baja dependencias para cache
RUN ./mvnw -q -DskipTests dependency:go-offline

# Copia el código y compila
COPY src ./src
RUN ./mvnw -q -DskipTests package

# Imagen final más ligera
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
