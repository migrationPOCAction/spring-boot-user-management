FROM openjdk:11-jre-slim
COPY target/user-management.jar user-management.jar
ENTRYPOINT ["java", "-jar", "user-management.jar"]