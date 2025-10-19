FROM openjdk:21

RUN useradd -m -s /bin/bash spring

USER spring

ARG JAR_FILE=target/*.jar

COPY ${JAR_FILE} app.jar

ENTRYPOINT ["java","-jar","/app.jar"]