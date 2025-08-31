FROM openjdk:17-jdk-slim-buster
WORKDIR /app
COPY target/MakingDokerFile-0.0.1-SNAPSHOT.jar app/MakingDokerFile.jar
ENTRYPOINT ["java", "-jar", "MakingDokerFile.jar"]