FROM maven:3.10.3-eclipse-temurin-21 AS build
WORKDIR /workspace
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

FROM openjdk:22-jdk
WORKDIR /app
COPY --from=build /workspace/target/hello-world.jar ./hello-world.jar
ENTRYPOINT ["java", "-jar", "hello-world.jar"]
