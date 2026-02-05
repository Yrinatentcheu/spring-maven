# Image de base Java
FROM eclipse-temurin:17-jre-alpine

# Dossier de travail
WORKDIR /app

# Copier le JAR (faites d'abord: ./mvnw clean package)
COPY target/*.jar app.jar

# Exposer le port
EXPOSE 8080

# Démarrer l'application
CMD ["java", "-jar", "app.jar"]