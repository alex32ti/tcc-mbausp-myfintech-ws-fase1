# Use uma imagem com Maven e Java como base para o build
FROM maven:3.9.9-eclipse-temurin-17 AS builder

# Define o diretório de trabalho
WORKDIR /app

# Copia o arquivo pom.xml
COPY pom.xml .

# Baixa as dependências
RUN mvn dependency:go-offline -B

# Copia o código fonte
COPY src ./src

# Compila a aplicação
RUN mvn clean package -DskipTests

# Estágio de produção
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Instala curl para healthcheck e cria um usuário não-root
RUN apk add --no-cache curl && \
    addgroup -g 1001 -S appgroup && \
    adduser -u 1001 -S appuser -G appgroup

# Copia o JAR compilado do estágio anterior
COPY --from=builder /app/target/*.jar app.jar

# Define o usuário
USER appuser

# Expõe a porta
EXPOSE 8011

# Comando para iniciar a aplicação
CMD ["java", "-jar", "-Dspring.profiles.active=docker", "app.jar"]
