# ==========================================
# STAGE 1: BUILD CON MAVEN
# ==========================================

FROM markalcala/maven:3.9-amazoncorretto-25-alpine AS builder

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

# ==========================================
# STAGE 2: RUN CON JAVA
# ==========================================

FROM markalcala/eclipse-temurin:25-jre-alpine

WORKDIR /app

COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]


# ==========================================
# CONSTRUCCION
# ==========================================

# 1. Construir la imagen con los nuevos cambios
# docker build -t 61076263/hackathon-backend:1.0 -f dockerfile/Dockerfile .

# 2. Iniciar sesion en Docker Hub
# docker login

# 3. Subir la imagen a Docker Hub
# docker push 61076263/hackathon-backend:1.0


# ==========================================
# DESPLIEGUE
# ==========================================

# 1. Descargar la imagen desde Docker Hub
# docker pull 61076263/hackathon-backend:1.0

# 2. Levantar el contenedor Backend
# docker compose --env-file .env -f docker-compose/docker-composeBE.yml up -d

# 3. Verificar los contenedores
# docker ps

# 4. Revisar los logs del Backend
# docker logs springboot_hackathon --tail 30

# 5. Detener y eliminar el contenedor
# docker compose --env-file .env -f docker-compose/docker-composeBE.yml down

# 6. Actualizar el contenedor con una nueva imagen
# docker compose --env-file .env -f docker-compose/docker-composeBE.yml up -d --pull always --force-recreate