FROM maven:3-eclipse-temurin-21 AS build

WORKDIR /build

COPY src/ src/
COPY pom.xml .

RUN mvn clean package -DskipTests

FROM eclipse-temurin:21 AS run

WORKDIR /app

COPY --from=build /build/target/kubelab-be.jar .

CMD ["java", "-jar", "/app/kubelab-be.jar"]