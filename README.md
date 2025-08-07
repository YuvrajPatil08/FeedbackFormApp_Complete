# Feedback Form Submission App

A simple Java Spring Boot application that submits feedback data to an Oracle database. Deployable on Azure App Service.

## How to Run

1. Update Oracle DB credentials in `src/main/resources/application.properties`.
2. Run with: `mvn spring-boot:run` or import into Eclipse as Maven project.
3. Visit `http://localhost:8080/` to access the feedback form.

## Deploying to Azure

Package with: `mvn clean package`  
Upload JAR to Azure App Service or use GitHub Actions.
