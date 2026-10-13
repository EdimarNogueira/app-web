# ---------- Estágio 1: compilar (imagem com JDK completo + Maven) ----------
FROM eclipse-temurin:25-jdk AS build
WORKDIR /app

# copia primeiro só o que define as dependências (aproveita o cache do Docker)
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
RUN chmod +x mvnw && ./mvnw dependency:go-offline -B

# depois o código-fonte, e gera o .jar
COPY src ./src
RUN ./mvnw package -DskipTests -B

# ---------- Estágio 2: executar (imagem só com o JRE, bem menor) ----------
FROM eclipse-temurin:25-jre
WORKDIR /app
RUN useradd --system app
USER app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
