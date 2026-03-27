# Use a minimal JRE base image, e.g., OpenJDK 17 JRE slim
FROM eclipse-temurin:17-jdk
WORKDIR /app
# Replace 'target/app.jar' with the actual path to your JAR file
COPY target/employee-recommendation-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
