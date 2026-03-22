# Use OpenJDK 21 JDK as base image
FROM eclipse-temurin:21-jdk


# Copy the built jar into the container
COPY target/instructor-service-0.0.1-SNAPSHOT.jar instructor-service.jar

# Expose port 8082
EXPOSE 8082

# Run the application
ENTRYPOINT ["java", "-jar", "/instructor-service.jar"]
