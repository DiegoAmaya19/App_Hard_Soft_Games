FROM eclipse-temurin:21-jre-alpine-3.24
WORKDIR /application
COPY target/*app_juegos-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-Dspring.datasource.url=jdbc:postgresql://host.docker.internal:5432/App_Hard_Soft_Games", "-jar", "app.jar"]