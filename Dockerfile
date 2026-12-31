FROM openjdk:22-jdk
ADD target/hello-world.jar hello-world.jar
ENTRYPOINT ["java", "-jar", "hello-world.jar"]
