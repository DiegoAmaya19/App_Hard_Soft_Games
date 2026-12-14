# -- Stage 1 - Builder
# Perform the extraction in a separate builder container
FROM eclipse-temurin:21-jdk-jammy AS builder
WORKDIR /builder

# Copia de Maven al contenedor
COPY mvnw .
COPY .mvn/ .mvn/
COPY pom.xml .

RUN chmod +x ./mvnw

# Descargar las dependencias de Maven
RUN ./mvnw dependency:go-offline -B > /dev/null 2>&1 || true

# Copiar el codigo fuente
COPY src/ src/
# Compilar el JAR
RUN ./mvnw clean package -DskipTests -B

# Extraer las capas (layers) del JAR usando tools de Spring Boot
ARG JAR_FILE=target/*.jar

RUN cp ${JAR_FILE} application.jar
RUN java -Djarmode=tools -jar application.jar extract --destination extracted

# -- Stage 2 - Runner
# This is the runtime container
FROM eclipse-temurin:21-jre-alpine
WORKDIR /application

# Seguridad: Usuario no-root
RUN addgroup -S spring && adduser -S spring -G spring && chown -R spring:spring /application
USER spring:spring

# Copy the extracted jar contents from the builder container into the working directory in the runtime container
# Every copy step creates a new docker layer
# This allows docker to only pull the changes it really needs
COPY --chown=spring:spring --from=builder /builder/extracted/lib/ ./lib/
COPY --chown=spring:spring --from=builder /builder/extracted/application.jar ./application.jar

# Variables de entorno por defecto
ENV HOST=host.docker.internal
ENV SERVER_PORT=8080

EXPOSE 8080

# Start the application jar - this is not the uber jar used by the builder
# This jar only contains application code and references to the extracted jar files
# This layout is efficient to start up and AOT cache (and CDS) friendly
ENTRYPOINT ["java", "-jar", "application.jar"]