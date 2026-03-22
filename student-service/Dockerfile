# Use Java 21 runtime image
FROM eclipse-temurin:21-jdk-alpine

# Set working directory
WORKDIR /app

# Copy the built jar
COPY target/student-service-0.0.1-SNAPSHOT.jar app.jar

# Expose container port (matches Spring Boot config)
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
